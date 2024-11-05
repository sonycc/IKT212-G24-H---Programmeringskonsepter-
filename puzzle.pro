
:- include('basic_func.pro').

puzzles([]).

status(nw). status(ne). status(sw). status(se). status(horiz). status(vert). status(unknown). status(imp).
con(X):- member(X, [0,1,-1]).

node(S, 1, X, Y, 1) :- con(X), con(Y), X \= 1, Y \= 1 -> S = nw.
node(S, 1, 1, X, Y) :- con(X), con(Y), X \= 1, Y \= 1 -> S = ne.
node(S, X, Y, 1, 1) :- con(X), con(Y), X \= 1, Y \= 1 -> S = sw.
node(S, X, 1, 1, Y) :- con(X), con(Y), X \= 1, Y \= 1 -> S = se.
node(S, X, 1, Y, 1) :- con(X), con(Y), X \= 1, Y \= 1 -> S = horiz.
node(S, 1, X, 1, Y) :- con(X), con(Y), X \= 1, Y \= 1 -> S = vert.
node(Status, N, E, S, W) :- con(N), con(E), con(S), con(W), sum_false_con([N, E, S, W], Sum_false), Sum_false > 2 -> Status = imp.
node(Status, N, E, S, W) :- con(N), con(E), con(S), con(W), sum_unknown_con([N, E, S, W], Sum_unknown), Sum_unknown > 2 -> Status = unknown.


puzzle(X, Y, Grid, HintsCol, HintsRow) :-
    %Grid = [[_, _, _, _],
    %        [_, _, _, _],
    %        [_, _, _, _],
    %        [_, node(status(ne), _, _, _, _), _, _]],
    length(HintsCol, Y),
    length(HintsRow, X).