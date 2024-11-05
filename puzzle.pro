
:- include('basic_func.pro').

puzzles([]).

status(nw). status(ne). status(sw). status(se). status(horiz). status(vert). status(unknown). status(imp).
con(X):- member(X, [0,1,-1]).

% Get connections from status
%node(Status, N, E, S, W) :- status(Status), (Status = nw -> N = 1, E = -1, S = -1, W = 1) ; (Status = ne -> N = 1, E = 1, S = -1, W = -1).

% Get status from connections
node(S, 1, X, Y, 1,_,_) :- con(X), con(Y), X \= 1, Y \= 1 -> S = nw.
node(S, 1, 1, X, Y,_,_) :- con(X), con(Y), X \= 1, Y \= 1 -> S = ne.
node(S, X, Y, 1, 1,_,_) :- con(X), con(Y), X \= 1, Y \= 1 -> S = sw.
node(S, X, 1, 1, Y,_,_) :- con(X), con(Y), X \= 1, Y \= 1 -> S = se.
node(S, X, 1, Y, 1,_,_) :- con(X), con(Y), X \= 1, Y \= 1 -> S = horiz.
node(S, 1, X, 1, Y,_,_) :- con(X), con(Y), X \= 1, Y \= 1 -> S = vert.
node(Status, N, E, S, W,_,_) :- con(N), con(E), con(S), con(W), sum_false_con([N, E, S, W], Sum_false), Sum_false > 2 -> Status = imp.
node(Status, N, E, S, W,_,_) :- con(N), con(E), con(S), con(W), sum_unknown_con([N, E, S, W], Sum_unknown), Sum_unknown >= 1 -> Status = unknown.

link_node(node(_,A,B,C,D, X, Y), Size_X, Size_Y):- 
                                    (A \= 0, X \= 0 -> node(_,_,_,A,_, X-1, Y)),
                                    (B \= 0, Y \= 0 -> node(_,_,_,_,B, X, Y-1)),
                                    (C \= 0, X \= Size_X-1 -> node(_,C,_,_,_, X+1, Y)),
                                    (D \= 0, Y \= Size_Y-1 -> node(_,_,D,_,_, X, Y+1)).

puzzle(X, Y, Grid, HintsCol, HintsRow) :-
    Grid = [[_, _, _, _],
            [_, _, _, _],
            [_, _, _, _],
            [_, node(status(ne), _, _, _, _), _, _]],
    length(HintsCol, Y),
    length(HintsRow, X).