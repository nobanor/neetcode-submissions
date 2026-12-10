from typing import List, Tuple


def best_student(scores: List[Tuple[str, int]]) -> str:

    top_student = scores[0][0]
    top_score = scores[0][1]
    
    for name, score in scores:
        if(top_score < score):
            top_student = name
            top_score = score
    
    return top_student
    pass


# do not modify below this line
print(best_student([("Alice", 90), ("Bob", 80), ("Charlie", 70)]))
print(best_student([("Alice", 90), ("Bob", 80), ("Charlie", 100)]))
print(best_student([("Alice", 90), ("Bob", 100), ("Charlie", 70)]))
print(best_student([("Alice", 90), ("Bob", 90), ("Charlie", 80), ("David", 100)]))
