:- use_module(library(clpfd)).
:- include('new_basic.pro').
:- use_module(library(lists)).

%     imp        nw         ne         sw         se        horiz       vert
status(0). status(1). status(2). status(3). status(4). status(5). status(6).

north(3). north(4). north(6).
east(1). east(3). east(5).
south(1). south(2). south(6).
west(2). west(4). west(5).

puzzle(1, 2, 2, [[5,3],[0,6]], [2,1], [1,2], 1, 2).
puzzle(2, 2, 3, [[5,_,_],[_,6,_]], [2,1], [1,2,0], 1, 2).
puzzle(3, 3, 3, [[_, _, _],[_, _, _],[_, _, _]], [3, 2, 2], [3, 1, 3], 3, 3).
puzzle(4, 4, 4, [[_,_,_,_], [_,_,_,_], [1,_,_,_], [4,_, _, _]], [3, 3, 4, 2], [3, 4, 2, 3], 3, 1).
puzzle(42, 4, 4, [[_,_,_,_], [_,_,_,_], [_,_,_,_], [_, 1, 2, _]], [4, 2, 2, 4], [4, 2, 2, 4], 2, 4).
puzzle(3, 3, 3, [[_,_,_], [_,_,_], [1,4, _]], [3, 2, 3], [3, 2, 3], 3, 2).
puzzle(5, 5, 5, [[_,_,_,_,_], [_,_,_,_,_], [1,_,_,_,_], [_,_,_,_,_], [_,_,4,_,_]], [2, 4, 5, 4, 2], [2, 3, 3, 5, 4], 3, 3).
puzzle(6, 6, 6, [[_,_,_,_,_,_],
                [_,_,_,_,_,_],
                [_,_,_,_,_,_],
                [_,_,_,_,_,_],
                [_,_,_,_,_,_],
                [6,_,_,_,_,6]], [6, 2, 2, 2, 2, 2], [6, 1, 1, 1, 1, 6], 6, 6).
puzzle(7, 7, 7, [[_,_,_,_,4,_,_],
                [_,_,_,_,_,_,_],
                [_,_,_,_,_,_,_],
                [_,_,_,_,_,_,_],
                [1,_,_,_,_,_,_],
                [_,_,_,_,_,_,_],
                [_,_,_,4,_,_,_]], [2, 3, 5, 3, 5, 4, 2], [2, 2, 1, 4, 6, 4, 5], 5, 4).

validate_grid([], _, _, _, _, _).

validate_grid([R1, R2, R3|T], [HR1, HR2, HR3|HT], X, SX, FY, Size_X):-
                    !,
                    validate_element(R1, X),
                    validate_S3_row(R1, HR1),
                    check_s3_adjacent(R1, X, 1, SX, FY, Size_X),
                    write("R1"), write(R1), nl,
                    
                    X1 is X+1, 
                    validate_element(R2, X1),
                    validate_S3_row(R2, HR2),
                    check_s3_adjacent(R2, X1, 1, SX, FY, Size_X),
                    write("R2"), write(R2), nl,

                    X2 is X1+1,
                    validate_element(R3, X2),
                    validate_S3_row(R3, HR3),
                    check_s3_adjacent(R3, X2, 1, SX, FY, Size_X),

                    check_s3_up_und(R1, X, 1, SX, FY, Size_X),
                    check_s3_up_und(R2, X1, 1, SX, FY, Size_X),
                    (X = Size_X -> check_s3_up_und(R3, X2, 1, SX, FY, Size_X); true),
                    write("R3"), write(R3), nl,

                    X3 is X2+1, 
                    validate_grid(T, HT, X3, SX, FY, Size_X).

validate_grid([R1, R2|_], [HR1, HR2|_], X, SX, FY, Size_X):-
                    !,
                    validate_element(R1, X),
                    validate_S3_row(R1, HR1),
                    check_s3_adjacent(R1, X, 1, SX, FY, Size_X),
                    X1 is X+1, 
                    validate_element(R2, X1),
                    validate_S3_row(R2, HR2),
                    check_s3_adjacent(R2, X1, 1, SX, FY, Size_X),

                    check_s3_up_und(R1, X, 1, SX, FY, Size_X),
                    check_s3_up_und(R2, X1, 1, SX, FY, Size_X).

validate_grid([R1|_], [HR1|_], X, SX, FY, Size_X):-
                    !,
                    validate_element(R1, X),
                    validate_S3_row(R1, HR1),
                    check_s3_adjacent(R1, X, 1, SX, FY, Size_X),

                    check_s3_up_und(R1, X, 1, SX, FY, Size_X).

%validate_grid([[R1, R2, R3]|[]], [[HR1, HR2, HR3]|_], X, SX, FY, Size_X):- 
%                    validate_element(R1, X),
%                    validate_S3_row(R1, HR1),
%                    check_s3_adjacent(R1, X, 1, SX, FY, Size_X),
%                    X1 is X+1, 
%                    validate_element(R2, X1),
%                    validate_S3_row(R2, HR2),
%                    check_s3_adjacent(R2, X1, 1, SX, FY, Size_X),
%                    X2 is X1+1,
%                    validate_element(R3, X2),
%                    validate_S3_row(R3, HR3),
%                    check_s3_adjacent(R3, X2, 1, SX, FY, Size_X),
%
%                    check_s3_up_und(R1, X, 1, SX, FY, Size_X),
%                   check_s3_up_und(R2, X1, 1, SX, FY, Size_X),
%                    check_s3_up_und(R3, X2, 1, SX, FY, Size_X).


                    
%validate_grid([Row|T], [HR|HT], X, SX, FY, Size_X):- 
%                    !, 
%                    validate_element(Row, X), 
%                    validate_S3_row(Row, HR),
%                    check_s3_adjacent(Row, X, 1, SX, FY, Size_X),
%                    X1 is X+1, validate_grid(T, HT, X1, SX, FY, Size_X).

validate_element([],_).
validate_element([[H|_]|T], 1):- !, status(H), not(south(H)), validate_element(T, 1).
validate_element([[H|_]|T], X):- status(H), validate_element(T, X).

check_s3_adjacent([], _, _, _, _, _).
check_s3_adjacent([H|T], X, Y, SX, FY, Size_X):- validate_s3_adj(H, X, Y, SX, FY, Size_X), Y1 is Y+1, check_s3_adjacent(T, X, Y1, SX, FY, Size_X).

validate_s3_adj([0, _, E, _, W], _, _, _, _, _):- not(east(E)), not(west(W)).
validate_s3_adj([1, _, E, _, W], X, Y, SX, FY, Size_X):- (not(east(E)), west(W)) ; (is_start(X, Y, SX); is_finish(Size_X, X, Y, FY)).
validate_s3_adj([2, _, E, _, W], X, Y, SX, FY, Size_X):- (east(E), not(west(W))) ; (is_start(X, Y, SX); is_finish(Size_X, X, Y, FY)).
validate_s3_adj([3, _, E, _, W], X, Y, SX, FY, Size_X):- (not(east(E)), west(W)) ; (is_start(X, Y, SX); is_finish(Size_X, X, Y, FY)).
validate_s3_adj([4, _, E, _, W], X, Y, SX, FY, Size_X):- (east(E), not(west(W))) ; (is_start(X, Y, SX); is_finish(Size_X, X, Y, FY)).
validate_s3_adj([5, _, E, _, W], X, Y, SX, FY, Size_X):- (east(E), west(W)) ; (is_start(X, Y, SX); is_finish(Size_X, X, Y, FY)).
validate_s3_adj([6, _, E, _, W], X, Y, SX, FY, Size_X):- (not(east(E)), not(west(W))) ; (is_start(X, Y, SX); is_finish(Size_X, X, Y, FY)).

check_s3_up_und([], _, _, _, _, _).
check_s3_up_und([H|T], X, Y, SX, FY, Size_X):- validate_s3_up_und(H, X, Y, SX, FY, Size_X), Y1 is Y+1, check_s3_up_und(T, X, Y1, SX, FY, Size_X).

validate_s3_up_und([0, N, _, S, _], _, _, _, _, _):- not(north(N)), not(south(S)).
validate_s3_up_und([1, N, _, S, _], X, Y, SX, FY, Size_X):- (not(south(S)), north(N)); (is_start(X, Y, SX); is_finish(Size_X, X, Y, FY)).
validate_s3_up_und([2, N, _, S, _], X, Y, SX, FY, Size_X):- (not(south(S)), north(N)); (is_start(X, Y, SX); is_finish(Size_X, X, Y, FY)).
validate_s3_up_und([3, N, _, S, _], X, Y, SX, FY, Size_X):- (south(S), not(north(N))); (is_start(X, Y, SX); is_finish(Size_X, X, Y, FY)).
validate_s3_up_und([4, N, _, S, _], X, Y, SX, FY, Size_X):- (south(S), not(north(N))); (is_start(X, Y, SX); is_finish(Size_X, X, Y, FY)).
validate_s3_up_und([5, N, _, S, _], X, Y, SX, FY, Size_X):- (not(south(S)), not(north(N))); (is_start(X, Y, SX); is_finish(Size_X, X, Y, FY)).
validate_s3_up_und([6, N, _, S, _], X, Y, SX, FY, Size_X):- (south(S), north(N)); (is_start(X, Y, SX); is_finish(Size_X, X, Y, FY)).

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


s2(Rows, Columns):- transpose(Rows, Columns).

get_row_hint(P, Hints):- puzzle(P,_,_, _, Hints, _).
get_col_hint(P, Hints):- puzzle(P,_,_, _, _, Hints).

validate_S12(List, Hint):- sum_elements_s12(List, Sum), Sum #= Hint.

validate_S3_row(List, Hint):- sum_elements_s3(List, Sum), Sum #= Hint.

validate_all_S12([], []).
validate_all_S12([H1|T1], [H2|T2]):- validate_S12(H1, H2), validate_all_S12(T1, T2).

s1_w_coordinates(S1, S1_w_c):- get_s1_w_c_rows(S1, S1_w_c, 1).

get_s1_w_c_rows([], [], _).
get_s1_w_c_rows([H|T], [H1|T1], X):- get_s1_w_c_row(H, H1, X, 1), X1 is X+1, get_s1_w_c_rows(T, T1, X1).

get_s1_w_c_row([], [], _, _).
get_s1_w_c_row([H|T], [H1|T1], X, Y):- H1 = [H, X, Y], Y1 is Y+1, get_s1_w_c_row(T, T1, X, Y1).

s3(Grid, S3):- get_s1_w_c_rows(Grid, S1, 1), s3_rows(S1, S3, Grid).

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

enough_imp(S1, N):- count_zeros(S1, ZeroCount), N #= ZeroCount.

count_zeros(Grid, ZeroCount) :-
    findall(0, (member(Row, Grid), member(0, Row)), Zeros),
    length(Zeros, ZeroCount).

first_row_valid([Row|_]):- south(A), member(A, Row).

run(PuzzleId, Result):- puzzle(PuzzleId, Size_X, _, S1, HR, HC, SX, FY),
                %sum_list(HR, Sum_elem),
                %N is Size_X * Size_Y - Sum_elem,
                s2(S1, S2),
                s3(S1, S3),
                !,
                validate_grid(S3, HR, 1, SX, FY, Size_X),
                write(S1), nl,
                validate_all_s3(S3, 1, SX, FY, Size_X),
                validate_all_S12(S2, HC),
                Result = S1.


                
