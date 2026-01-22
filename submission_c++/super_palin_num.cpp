#include <iostream>
#include <vector>
using namespace std;

bool super_palin_num(int num) {
    string num_s = to_string(num);
    if (to_string(num).length() == 1 && num != 0){
        return true;
    }
    
    bool flag = true;
    int index = 0;
    for (int i = 1; i < num_s.length(); i++){
        if(num_s[i] != num_s[index]){
            flag = false;
            break;
        }else{
            flag = true;
        }
    }
    return flag;
}

void max_number_divide_S_palin(int num){
    vector<int> palin_num;
    vector<int> max_num_divide;

    for (int i = 1; i < num; i++)
    {
        if (super_palin_num(i))
        {
            palin_num.push_back(i);
        }
    }

    for (int i = 1; i < num; i++)
    {
        for (int j = 0; j < palin_num.size(); j++)
        {
            if (i % palin_num[j] == 0 && i != palin_num[j])
            {
                max_num_divide.push_back(i);
            }
        }
    }

    for (int i = 0; i < palin_num.size(); i++)
    {
        cout << palin_num[i] << endl;
    }

    // return max_num_divide;
}


int main() {
    max_number_divide_S_palin(1234);
    
    return 0;
}