
append([], L, L).
append([H|T], L, [H|T1]):- append(T, L, T1).

contains([H|_], H).
contains([_|T], H):- contains(T, H).

sum_list([], 0).
sum_list([H|T], Sum):- sum_list(T, Sum1), Sum is Sum1 + H.

sum_true_con([], 0).
sum_true_con([H|T], Sum):- sum_true_con(T, Sum1), (H = 1 -> Sum is Sum1 + 1; Sum is Sum1).

sum_false_con([], 0).
sum_false_con([H|T], Sum):- sum_false_con(T, Sum1), (H = -1 -> Sum is Sum1 + 1; Sum is Sum1).

sum_unknown_con([], 0).
sum_unknown_con([H|T], Sum):- sum_unknown_con(T, Sum1), (H = 0 -> Sum is Sum1 + 1; Sum is Sum1).

member(X, [X|_]).
member(X, [_|T]):- member(X, T).

nth_element(0, [Element|_], Element).
nth_element(N, [_|Tail], Element) :- N > 0, N1 is N - 1, nth_element(N1, Tail, Element).