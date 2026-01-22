#include <iostream>

using namespace std;

int main() {
    int n;

    cin >> n;

    if (n >= 0 && n <= 50) {

        if(n == 1 && n <= 6)
            cout << 0;
        if (n == 7 && n <= 11)
            cout << 1;
        if (n == 12 && n <= 15)
            cout << 2;
        if (n == 16 && n <= 18)
            cout << 3;
        if (n >= 18)
            cout << 4;
        
    } else {
        cout << "N";
    }

}