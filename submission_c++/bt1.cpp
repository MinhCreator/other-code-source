#include <iostream>

using namespace std;

int main() {
    int n;

    cin >> n;

    if ((n < 2) || (n > 100)){
        cout << "N";

    }

    for (int i = 1; i <= n; i++){
        if (i % 2 == 0 || i % 3 == 0){
            cout << i << endl;
        }
    }

}