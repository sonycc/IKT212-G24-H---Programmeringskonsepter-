:- include('basic_func.pro').
puzzles([]).
puzzle(Size_x, Size_y, Grid, HintCol, RowCol).

status(NW). status(NE). status(SW). status(SE). status(HORIZ). status(VERT). status(UNKNOWN). status(IMP).
con(-1). con(0). con(1).
node(status(X), con(N), con(E), con(S), con(W)) :-
  sum_true_con([N, E, S, W], Sum_true),
  Sum_true =< 2, (X \= UNKNOWN, sum_false_con([N, E, S, W], Sum_false, Sum_false > 2)) -> X = IMP.

puzzle(4, 4, [[A,B,C,D],[E,F,G,H],[I,J,K,L],[M,N,O,P]], [4,2,3,3], [4,2,3,3]):-


:- X=[[_,_,_,_],[_,_,_,_],[_,_,_,_],[NW,SE,_,_]], puzzle(_,_,X,_,_), write(X), nl.