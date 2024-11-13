sum_elements([], 0).
sum_elements([H|T], Sum):- sum_elements(T, Sum1), (H \= 0 -> Sum is Sum1 + 1; Sum is Sum1).
