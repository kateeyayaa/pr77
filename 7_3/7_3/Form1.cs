using System;
using System.Collections.Generic;
using System.ComponentModel;
using System.Data;
using System.Drawing;
using System.Linq;
using System.Text;
using System.Threading.Tasks;
using System.Windows.Forms;
using static System.Windows.Forms.VisualStyles.VisualStyleElement;

namespace _7_3
{
    public partial class Form1 : Form
    {
        public Form1()
        {
            InitializeComponent();
        }

        private void button1_Click(object sender, EventArgs e)
        {
            double L;
            const double pi = 3.14;

            if (double.TryParse(textBox1.Text, out L) && L > 0)
            {
                double R = L / (2 * pi);
                double S = pi * R * R;

                label2.Text = "Радиус R = " + R.ToString("F2") +
                                   "\nПлощадь S = " + S.ToString("F2");
            }
            else
            {
                MessageBox.Show("Введите корректное значение длины окружности!",
                                "Ошибка",
                                MessageBoxButtons.OK,
                                MessageBoxIcon.Error);
            }
        }
    }
}
