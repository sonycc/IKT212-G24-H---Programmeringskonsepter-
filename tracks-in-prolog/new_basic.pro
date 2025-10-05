sum_elements_s3([], 0).
sum_elements_s3([[H|_]|T], Sum):- sum_elements_s3(T, Sum1), (H \= 0 -> Sum is Sum1 + 1; Sum is Sum1).

sum_elements_s12([], 0).
sum_elements_s12([H|T], Sum):- sum_elements_s12(T, Sum1), (H \= 0 -> Sum is Sum1 + 1; Sum is Sum1).
