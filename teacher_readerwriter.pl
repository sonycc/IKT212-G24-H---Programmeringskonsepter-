/********************* default files */
inputFile('unsolved.txt').
outputFile('solved.txt').
%outputFile(user).

/********************* solving the puzzle */
doSolve(P,P).

/********************* writing the result */
writeFullOutput(puzzle(4,4)):-
  write('size 4x4'), nl,
  write('3 4 2 3'), nl,
  write('  ╔ ═ ╗ 3'), nl,
  write('╔ ╝   ║ 3'), nl,
  write('╝ ╔ ═ ╝ 4'), nl,
  write('╔ ╝     2'), nl.
writeFullOutput(puzzle(5,5)):-
  write('size 5x5'), nl,
  write('2 3 3 5 4'), nl,
  write('      ╔ ╗ 2'), nl,
  write('╔ ╗   ║ ║ 4'), nl,
  write('╝ ║ ╔ ╝ ║ 5'), nl,
  write('  ╚ ╝ ╔ ╝ 4'), nl,
  write('    ╔ ╝   2'), nl.
writeFullOutput(P):- write('cannot solve puzzle: '), write(P), nl.

/********************** reading the input */
readProblem(puzzle(X,Y)):-
  findKW(size), readInt(X), readInt(Y), readLines(X,Y).

findKW(KW):- string_codes(KW,[H|T]), peek_code(H), readKW([H|T]), !.
findKW(_):- peek_code(-1), !, fail.
findKW(KW):- get_code(_), findKW(KW).

readKW([]):- get_code(_).
readKW([H|T]):- get_code(H), readKW(T).

readHintLine(0).
%For each number, read one characters and one space, at the end a newline instead of the space.
readHintLine(N):-   N>0,
                    N1 is N-1,
                    get_code(_),
                    get_code(_),
                    readHintLine(N1).

readLines(_,0).
readLines(X,Y):-    Y>0,
                    Y1 is Y-1,
                    readHintLine(X),
                    readLines(X,Y1).

readInt(N):-    get_code(M),
                handleCode(M,N).

handleCode(M,N):-   is_number_code(M,N1),
                    !,
                    continueInt(N1,N).
handleCode(-1,_):-  !,
                    fail. /* EOF */
handleCode(_,N):- readInt(N).

continueInt(O,N):- get_code(M), is_number_code(M,M1), !, H is 10*O+M1, continueInt(H,N).
continueInt(N,N).

is_number_code(N, N1):- N>=48,
                        N<58,
                        N1 is N-48.
is_number_code(95,0).

/*********************** global control: starting the algorithm and the reading */
input_output(IF,OF):- current_prolog_flag(argv,['--io',IF,OF]),!.
input_output(IF,OF):- inputFile(IF), outputFile(OF).

run:- seeing(X), write(seeing(X)), nl, fail.
run:-   input_output(IF,OF),
        write("Reading from: "),
        write(IF),
        write(", writing to: "),
        write(OF),
        nl,
        see(IF),
        tell(OF),
        findKW(puzzles),
        readInt(N),
        write('puzzles '),
        write(N),
        nl,
        solvePuzzles(N),
        told,
        seen,
        !.
        
run:- told, seen. /* close the files in case of errors */

solvePuzzles(0).
solvePuzzles(N):- N>0, readProblem(P), doSolve(P, S), writeFullOutput(S), !, N1 is N-1, solvePuzzles(N1).

:- run.
:- halt.