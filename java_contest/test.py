import random as rd
def gen_data_sql(quantity_data, TableName):

    for i in range(quantity_data):
        random_uid = rd.randint(12, 100000)
        random_name = rd.choice(["A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "S", "T", "U", "V", "W", "X", "Y", "Z"])
        random_price = rd.randint(1, 1000)
        random_ammount = rd.randint(1, 1000)
        print(f"INSERT INTO `{TableName}_inventory` (`id`, `name`, `price`, `amount`) VALUES ({random_uid}, '{random_name}', {random_price}, {random_ammount});")


gen_data_sql(100, "testvn")
