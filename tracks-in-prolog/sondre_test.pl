% Facts
parent(john, mary).
parent(john, tom).
parent(susan, mary).
parent(susan, tom).
parent(mary, alice).
parent(mary, bob).
parent(tom, charlie).

% Rules
sibling(X, Y) :- parent(Z, X), parent(Z, Y), X \= Y.

grandparent(X, Y) :- parent(X, Z), parent(Z, Y).

% Example Queries:
% 1. ?- sibling(mary, tom).
%    Expected result: true.
%
% 2. ?- grandparent(john, alice).
%    Expected result: true.
%
% 3. ?- sibling(alice, bob).
%    Expected result: true.
%
% 4. ?- grandparent(susan, charlie).
%    Expected result: true.
%
% 5. ?- sibling(tom, mary).
%    Expected result: true.
%
% 6. ?- grandparent(john, charlie).
%    Expected result: true.
