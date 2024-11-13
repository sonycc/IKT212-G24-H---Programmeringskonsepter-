:- use_module(library(clpfd)).
:- include('new_basic.pro').
:- use_module(library(lists)).

%     imp        nw         ne         sw         se        horiz       vert
status(0). status(1). status(2). status(3). status(4). status(5). status(6).

% Til S3
north(3). north(4). north(6).
east(1). east(3). east(5).
south(1). south(2). south(6).
west(2). west(4). west(5).

validate_grid([]).
validate_grid([H|T]):- validate_grid(T), validate_element(H).

validate_element([]).
validate_element([H|T]):- validate_element(T), status(H).

validate_all_s3([],_,_,_,_).
validate_all_s3([H|T], X, SX, FY, Size_X):- validate_s3_rows(H, X, 1, SX, FY, Size_X), X1 is X+1, validate_all_s3(T, X1, SX, FY, Size_X).

validate_s3_rows([],_,_,_,_,_).
validate_s3_rows([H|T], X, Y, SX, FY, Size_X):- validate_s3(H, X, Y, SX, FY, Size_X), Y1 is Y+1, validate_s3_rows(T, X, Y1, SX, FY, Size_X).

validate_s3([0, H2, H3, H4, H5], _, _, _, _, _):- not(north(H2)), not(east(H3)), not(south(H4)), not(west(H5)).
validate_s3([1, H2, H3, H4, H5], X, Y, SX, FY, Size_X):- not(east(H3)), not(south(H4)), ((north(H2), west(H5)); (is_start(X, Y, SX); is_finish(Size_X, X, Y, FY))).
validate_s3([2, H2, H3, H4, H5], X, Y, SX, FY, Size_X):- not(south(H4)), not(west(H5)), ((north(H2), east(H3)); (is_start(X, Y, SX); is_finish(Size_X, X, Y, FY))).
validate_s3([3, H2, H3, H4, H5], X, Y, SX, FY, Size_X):- not(north(H2)), not(east(H3)), ((south(H4), west(H5)); (is_start(X, Y, SX); is_finish(Size_X, X, Y, FY))).
validate_s3([4, H2, H3, H4, H5], X, Y, SX, FY, Size_X):- not(north(H2)), not(west(H5)), ((east(H3), south(H4)); (is_start(X, Y, SX); is_finish(Size_X, X, Y, FY))).
validate_s3([5, H2, H3, H4, H5], X, Y, SX, FY, Size_X):- not(north(H2)), not(south(H4)), ((west(H5), east(H3)); (is_start(X, Y, SX); is_finish(Size_X, X, Y, FY))).
validate_s3([6, H2, H3, H4, H5], X, Y, SX, FY, Size_X):- not(east(H3)), not(west(H5)), ((north(H2), south(H4)); (is_start(X, Y, SX); is_finish(Size_X, X, Y, FY))).

is_start(X, 1, X).
is_finish(X, X, Y, Y).

find_start_finish(S1, SX, FY):- s2(S1, [H|_]), east(S_elem), nth1(SX, H, S_elem), 
                                    length(S1, Size_X), nth1(Size_X, S1, LastRow), north(F_elem), nth1(FY, LastRow, F_elem).
puzzle(1, 2, 2, [[5,3],[0,6]], [2,1], [1,2], 1, 2).
puzzle(2, 2, 3, [[5,_,_],[_,6,_]], [2,1,1], [1,3,0], 1, 2).
puzzle(4, 4, 4, [[_,_,_,_], [_,_,_,_], [_,_,_,_], [1,4, _, _]], [4, 2, 3, 3], [4, 2, 3, 3], 4, 2).
puzzle(3, 3, 3, [[_,_,_], [_,_,_], [1,4, _]], [3, 2, 3], [3, 2, 3], 3, 2).

s2(Rows, Columns):- transpose(Rows, Columns).

get_row_hint(P, Hints):- puzzle(P,_,_, _, Hints, _).
get_col_hint(P, Hints):- puzzle(P,_,_, _, _, Hints).

validate_S12(List, Hint):- sum_elements(List, Sum), Sum #= Hint, !.

validate_all_S12([], []).
validate_all_S12([H1|T1], [H2|T2]):- validate_S12(H1, H2), validate_all_S12(T1, T2).

s1_w_coordinates(S1, S1_w_c):- get_s1_w_c_rows(S1, S1_w_c, 1).

get_s1_w_c_rows([], [], _).
get_s1_w_c_rows([H|T], [H1|T1], X):- X1 is X+1, get_s1_w_c_rows(T, T1, X1), get_s1_w_c_row(H, H1, X, 1).

get_s1_w_c_row([], [], _, _).
get_s1_w_c_row([H|T], [H1|T1], X, Y):- Y1 is Y+1, get_s1_w_c_row(T, T1, X, Y1), H1 = [H, X, Y].

s3(Grid, S3):- s1_w_coordinates(Grid, S1), s3_rows(S1, S3, Grid).

s3_rows([], [], _).
s3_rows([H|T], [H1|T1], Grid):- s3_row(H, H1, Grid), s3_rows(T, T1, Grid).

s3_row([], [], _).
s3_row([[Status, X, Y]|T], [[Status, North, East, South, West]|T1], S1):-
                                          X1 is X-1, Y1 is Y+1, X2 is X+1, Y2 is Y-1,
                                          find_element(S1, X1, Y, North),
                                          find_element(S1, X, Y1, East),
                                          find_element(S1, X2, Y, South),
                                          find_element(S1, X, Y2, West),
                                          s3_row(T, T1, S1).

find_element(S1, X, Y, Element):- length(S1, MaxX),
                                  nth1(1, S1, FirstRow),
                                  length(FirstRow, MaxY),

                                  (between(1, MaxX, X), between(1, MaxY, Y)
                                  ->  nth1(X, S1, Row),
                                      nth1(Y, Row, Element)
                                  ;   Element = []).

run(PuzzleId, Result):- puzzle(PuzzleId, Size_X, _, S1, HR, HC, SX, FY),
                validate_grid(S1),
                s3(S1, S3), 
                validate_all_s3(S3, 1, SX, FY, Size_X),
                validate_all_S12(S1, HR), 
                s2(S1, S2), 
                validate_all_S12(S2, HC),
                Result = S1.


                
