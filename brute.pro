
status(nw). status(ne). status(sw). status(se). status(horiz). status(vert). status(unknown). status(imp).

puzzle(1, 2, 2).

node(1, 1,1, horiz).
node(1, 1,2, unknown).
node(1, 2,1, unknown).
node(1, 2,2, vert).

run(P):- puzzle(P, Size_X, Size_Y),
          

