#include<iostream>
#include<vector>
using namespace std;

int main() {

    // Iterate over 1 to 6
    // |-> for each -> check divisibility
    //      |--> i%3 and i%5
    //           answer push

    int n;
    vector<string> answer;
    cout<<"Enter the value of n: ";
    cin>>n;

    for(int i=1; i<=n; i++){
        if(i%3 == 0 && i%5 == 0){
            answer.push_back("FizzBuzz");
        } else if(i%3 == 0) {
            answer.push_back("Fizz");
        } else if(i%5 == 0) {
            answer.push_back("Buzz");
        } else {
            answer.push_back(to_string(i));
        }

        //1 -> "1"
    }

    for(int i=0; i<=n; i++){
        cout<<answer[i]<<" ";
    }

    return 0;
}