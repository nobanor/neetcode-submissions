from typing import List, Dict

def create_dict(name: str, age: int) -> Dict[str, int]:

    new_dict = {name: age}

    return new_dict
    pass


def list_to_dict(words: List[str]) -> Dict[str, int]:

    new_dict = {}
    for i in range(len(words)):
        new_dict[words[i]] = i
    
    return new_dict
    pass



# don't modify code below this line
print(create_dict("Alice", 25))
print(create_dict("Jane", 35))
print(create_dict("Joe", 45))

print(list_to_dict(["Alice", "Jane", "Joe"]))
print(list_to_dict(["Apple", "Banana", "Watermelon", "Pineapple"]))
