
status(nw). status(ne). status(sw). status(se). status(horiz). status(vert). status(unknown). status(imp).
con(X):- member(X, [0,1,-1]).

node(Puzzle, X, Y, Status, N, E, S, W):- status(Status), con(N), con(E), con(S), con(W), 
                                          puzzle(Puzzle,Size_X,Size_Y), X > 0, Y > 0, X =< Size_X, Y =< Size_Y.

node(1, 1,1, horiz, -1, 1, -1, 1).
node(1, 1,2, unknown, 0, 0, 0, 0).
node(1, 2,1, unknown, 0, 0, 0, 0).
node(1, 2,2, vert, 1, -1, 1, -1).

%notContainsEmpty(P):- not(node(P,_,_,unknown,_,_,_,_)).

%puzzle(N, X, Y).
puzzle(1, 2, 2).

adjacent(X1, Y1, X2, Y2, Direction):- (X1 is X2, Y1 is Y2+1 -> Direction = west); 
                                      (X1 is X2, Y1 is Y2-1 -> Direction = east); 
                                      (X1 is X2+1, Y1 is Y2 -> Direction = north); 
                                      (X1 is X2-1, Y1 is Y2 -> Direction = south).

connects(X1, Y1, X2, Y2):-  node(X1, Y1, _, N1, E1, S1, W1),
                            node(X2, Y2, _, N2, E2, S2, W2),
                            adjacent(X1, Y1, X2, Y2, Direction),
                            ((Direction == west,  E1 == 1, W2 == 1);
                            (Direction == east,  W1 == 1, E2 == 1);
                            (Direction == north, S1 == 1, N2 == 1);
                            (Direction == south, N1 == 1, S2 == 1)).

node(_,_,_,S, 1, X, Y, 1,_,_) :- con(X), con(Y), X \= 1, Y \= 1 -> S = nw.
node(_,_,_,S, 1, 1, X, Y,_,_) :- con(X), con(Y), X \= 1, Y \= 1 -> S = ne.
node(_,_,_,S, X, Y, 1, 1,_,_) :- con(X), con(Y), X \= 1, Y \= 1 -> S = sw.
node(_,_,_,S, X, 1, 1, Y,_,_) :- con(X), con(Y), X \= 1, Y \= 1 -> S = se.
node(_,_,_,S, X, 1, Y, 1,_,_) :- con(X), con(Y), X \= 1, Y \= 1 -> S = horiz.
node(_,_,_,S, 1, X, 1, Y,_,_) :- con(X), con(Y), X \= 1, Y \= 1 -> S = vert.
node(_,_,_,Status, N, E, S, W,_,_) :- con(N), con(E), con(S), con(W), sum_false_con([N, E, S, W], Sum_false), Sum_false > 2 -> Status = imp.
node(_,_,_,Status, N, E, S, W,_,_) :- con(N), con(E), con(S), con(W), sum_unknown_con([N, E, S, W], Sum_unknown), Sum_unknown >= 1 -> Status = unknown.

