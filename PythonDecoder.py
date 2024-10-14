import sys
from fileinput import close

import jones_proto_pb3

#sys arguments
infile = sys.argv[1]
outfile = sys.argv[2]

# Mapping the char to the celltype
CELL_MAP = {
    '_': jones_proto_pb3.Cell.EMPTY,
    '║': jones_proto_pb3.Cell.VERTICAL,
    '═': jones_proto_pb3.Cell.HORIZONTAL,
    '╔': jones_proto_pb3.Cell.NW,
    '╗': jones_proto_pb3.Cell.NE,
    '╚': jones_proto_pb3.Cell.SW,
    '╝': jones_proto_pb3.Cell.SE
}

# Function to parse the text file and populate a Puzzles Protobuf message
def parse_puzzles_from_text():
    # Create an instance of the Puzzles message
    puzzles = jones_proto_pb3.Puzzles()
    current_puzzle = None
    total_puzzles = 0

    with open(infile, "r") as f:
        for line in f:
            line = line.strip()

            if line.startswith("puzzles"):
                #How many puzzles we can expect
                total_puzzles = int(line.split()[1])
                continue

            if line.startswith("size"):
                #"size" denotes that we encounter a new puzzle. If we already have a puzzle in our hand we need to push it to the stack
                if current_puzzle:
                    puzzles.puzzle.append(current_puzzle)

                # Create a new Puzzle
                current_puzzle = jones_proto_pb3.Puzzle()
                continue

            if current_puzzle and len(current_puzzle.colHints) == 0:
                # This is the line with column hints
                col_hints = [int(hint) for hint in line.split()]
                current_puzzle.colHints.extend(col_hints)
                continue

            # Process rows with cells and row hints
            if current_puzzle:
                parts = line.split()
                cells_str = parts[:-1]  # The cells part of the line
                row_hint = int(parts[-1])  # The last part of the line is the row hint

                # Create a new Row
                row = jones_proto_pb3.Row()

                # Populate the Row with cells
                for cell_char in cells_str:
                    cell = jones_proto_pb3.Cell()
                    cell.type = CELL_MAP.get(cell_char, jones_proto_pb3.Cell.EMPTY)
                    row.cell.append(cell)

                # Add the row to the puzzle
                current_puzzle.row.append(row)

                # Add the row hint to the puzzle
                current_puzzle.rowHints.append(row_hint)

        f.close()

        #Append the last puzzle
        if current_puzzle:
            puzzles.puzzle.append(current_puzzle)

    # Check if the number of parsed puzzles matches the expected count
    if len(puzzles.puzzle) != total_puzzles:
        raise ValueError(f"Expected {total_puzzles} puzzles, but found {len(puzzles.puzzle)}")

    return puzzles

# Function to serialize the Protobuf message to a binary file
def write_to_file(puzzles):
    with open(outfile, "wb") as f:
        f.write(puzzles.SerializeToString())  #Serialize the Protobuf message to binary

    f.close()

# Main function to parse the text file and serialize it into a Protobuf binary file
puzzles_from_text = parse_puzzles_from_text()  # Parse the text into a Protobuf structure
write_to_file(puzzles_from_text)  # Write the Protobuf message to a binary file
