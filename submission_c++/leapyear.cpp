#include <iostream>

using namespace std;

int main() {
    int n;

    cin >> n;

    if(n < 1500 || n > 2030) {
        cout << "N";
    }else{

    if(n % 4 == 0) {
        if(n % 100 == 0) {
            if(n % 400 == 0) {
                cout << "YES";
            } else {
                cout << "NO";
            }
        } else {
            cout << "YES";
        }
    } else {
        cout << "NO";
    }
    }
}