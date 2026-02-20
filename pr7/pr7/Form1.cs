using System;
using System.Collections.Generic;
using System.ComponentModel;
using System.Data;
using System.Drawing;
using System.Linq;
using System.Text;
using System.Threading.Tasks;
using System.Windows.Forms;

namespace pr7
{
    public partial class Form1 : Form
    {
        public Form1()
        {
            InitializeComponent();
        }

        private void button1_Click(object sender, EventArgs e)
        {
            int workingDays;

            if (int.TryParse(textBox1.Text, out workingDays) && workingDays >= 0)
            {
                int hoursPerDay = 8;
                int totalHours = workingDays * hoursPerDay;

                label2.Text = "Количество рабочих часов в месяце: " + totalHours;
            }
            else
            {
                MessageBox.Show("Введите корректное количество рабочих дней!",
                                "Ошибка",
                                MessageBoxButtons.OK,
                                MessageBoxIcon.Error);
            }
        }
    }
}
