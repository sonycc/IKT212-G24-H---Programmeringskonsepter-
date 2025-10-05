:- include('basic_func.pro').
:- include('node.pro').


make_cordinates(T, Size_X, Size_Y, Size_X, Size_Y, Grid_1):- 
    %
make_cordinates(T, Size_X, Size_Y, Size_X, Y, Grid_1):- 
make_cordinates(T, Size_X, Size_Y, Size_X, Y, Grid_1):- 
    





make_cordinates([H|T], Size_X, Size_Y, X, Y, Grid_1):-
    X > 0, X =< Size_X, 
    Y > 0, Y =< Size_Y, 
    
make_cordinates(T, Size_X, Size_Y, X+1, Y, Grid_1)
make_cordinates(T, Size_X, Size_Y, 1, Y+1, Grid_1)



make_cordinates
make_cordinates_row()