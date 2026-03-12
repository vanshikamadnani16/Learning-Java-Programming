import java.util.Scanner;
public class Quiz 
{
    public static void main(String[] args) 
    {
        Scanner scanner = new Scanner(System.in);
        String Questions[ ]=
        {
            "1. Which country hosted the AI Impact Summit 2026?",
            "2. Where was India's first semiconductor assembly and test facility inaugurated in 2026?",
            "3. How many PM MITRA Mega Textile Parks has the Government of India approved?",
            "4. Which country has been the largest rice exporter in the world in recent years?",
            "5. Which country will host the 18th BRICS Summit in 2026?",
            "6. Who won the 2026 ICC Men's T20 World Cup Final?",
            "7. Which stadium hosted the 2026 T20 World Cup Final?",
            "8. ECOSOC is a principal organ of which organization?",
            "9. What does BRICS mainly represent?",
            "10. Which Indian Prime Minister is chairing the BRICS 2026 presidency?", 
        };       
        String Options[ ][ ]=
        {
            {"A. India", "B. USA", "C. China", "D. Germany"},
            {"A. Bengaluru", "B. Sanand", "C. Pune", "D. Chennai"},
            {"A. 5", "B. 7", "C. 10", "D. 12"},
            {"A. India", "B. Thailand", "C. Vietnam", "D. Pakistan"},
            {"A. Russia", "B. Brazil", "C. India", "D. South Africa"},
            {"A. New Zealand", "B. England", "C. Australia", "D. India"},
            {" A. Wankhede Stadium", "B. Eden Gardens", "C. Narendra Modi Stadium", "D. M. Chinnaswamy Stadium"},
            {"A. United Nations (UN)", "B. World Bank", "C. International Monetary Fund (IMF)", "D. World Health Organization (WHO)"},
            {"A. Economic cooperation among developing countries", "B. Military alliance among emerging economies", "C. Cultural exchange program among BRICS nations", "D. Environmental collaboration among member countries"},
            {"A. Manmohan Singh", "B. Narendra Modi", "C. Atal Bihari Vajpayee", "D. Indira Gandhi"}
            
        };
        char CorrectAnswers[ ]= {'A', 'B', 'B', 'A', 'C', 'D', 'C', 'A', 'A', 'B'};
        long Prize[ ]= {1000, 2000, 3000, 5000, 10000, 20000, 40000, 80000, 160000, 3200000};
        boolean lifelineUsed = false;
        char answer;
        System.out.println("====================================");
        System.out.println("        WELCOME TO QUIZ GAME        ");
        System.out.println("====================================\n");
        for(int i = 0; i < 10; i++)
        {
            System.out.println(Questions[i]);
            for(int j = 0; j < 4; j++)
            {
                System.out.println(Options[i][j]);
            }
            System.out.print("\nEnter your answer (A/B/C/D)");
            if(!lifelineUsed)
                System.out.print(" | L for 50-50");
            System.out.print(" | Q to Quit: ");
            answer = scanner.next().charAt(0);
            // Quit option
            if(answer == 'Q' || answer == 'q')
            {
                System.out.println("\nYou chose to quit.\n");
                break;
            }
            // Lifeline option
            if((answer == 'L' || answer == 'l') && !lifelineUsed)
            {
                lifelineUsed = true;
                System.out.println("\n50-50 Lifeline Activated!\n");
                // Show correct answer and one wrong answer
                System.out.println("Possible Options:\n");
                System.out.println(Options[i][CorrectAnswers[i] - 'A']);
                // show one extra wrong option
                for(int j = 0; j < 4; j++)
                {
                    if(j != (CorrectAnswers[i] - 'A'))
                    {
                        System.out.println(Options[i][j]);
                        break;
                    }
                }
                System.out.print("Enter your answer: ");
                answer = scanner.next().charAt(0);
            }
            // Check Answer
            if(answer == CorrectAnswers[i] || answer == Character.toLowerCase(CorrectAnswers[i]))
            {
                System.out.println("Correct Answer!");
                System.out.println("Congratulations! You have earned " + Prize[i] + " points.");
            }
            else
            {
                System.out.println("Wrong Answer! Game Over.\n");
                break;
            }
        }
    }
}















































































        //         string questions[5] = {
//         "What is the capital of India?",
//         "Which language is used for system programming?",
//         "Who is known as Father of C Language?",
//         "Which data structure uses FIFO?",
//         "Which company developed Java?"
//     };

//     string options[5][4] = {
//         {"A. Mumbai", "B. Delhi", "C. Kolkata", "D. Chennai"},
//         {"A. Python", "B. Java", "C. C", "D. HTML"},
//         {"A. Dennis Ritchie", "B. Bjarne Stroustrup", "C. James Gosling", "D. Charles Babbage"},
//         {"A. Stack", "B. Queue", "C. Tree", "D. Graph"},
//         {"A. Microsoft", "B. Apple", "C. Sun Microsystems", "D. Google"}
//     };

//     char correctAnswers[5] = {'B', 'C', 'A', 'B', 'C'};
//     int prize[5] = {1000, 2000, 3000, 4000, 5000};

//     int score = 0;
//     bool lifelineUsed = false;
//     char answer;

//     cout << "====================================\n";
//     cout << "        WELCOME TO QUIZ GAME        \n";
//     cout << "====================================\n\n";

//     for(int i = 0; i < 5; i++)
//     {
//         cout << "Q" << i+1 << ": " << questions[i] << "\n";

//         for(int j = 0; j < 4; j++)
//         {
//             cout << options[i][j] << "\n";
//         }

//         cout << "\nEnter your answer (A/B/C/D)";
        
//         if(!lifelineUsed)
//             cout << " | L for 50-50";

//         cout << " | Q to Quit: ";

//         cin >> answer;

//         // Quit option
//         if(answer == 'Q' || answer == 'q')
//         {
//             cout << "\nYou chose to quit.\n";
//             break;
//         }

//         // Lifeline option
//         if((answer == 'L' || answer == 'l') && !lifelineUsed)
//         {
//             lifelineUsed = true;
//             cout << "\n50-50 Lifeline Activated!\n";

//             // Show correct answer and one wrong answer
//             cout << "Possible Options:\n";

//             cout << options[i][correctAnswers[i] - 'A'] << "\n";

//             // show one extra wrong option
//             for(int j = 0; j < 4; j++)
//             {
//                 if(j != (correctAnswers[i] - 'A'))
//                 {
//                     cout << options[i][j] << "\n";
//                     break;
//                 }
//             }

//             cout << "Enter your answer: ";
//             cin >> answer;
//         }

//         // Check Answer
//         if(answer == correctAnswers[i] || answer == correctAnswers[i] + 32)
//         {
//             cout << "Correct Answer!\n\n";
//             score += prize[i];
//         }
//         else
//         {
//             cout << "Wrong Answer! Game Over.\n";
//             break;
//         }
//     }

//     cout << "\n====================================\n";
//     cout << "Your Total Winning Amount: Rs. " << score << endl;
//     cout << "Thank You For Playing!\n";
//     cout << "====================================\n";
//     }
// }
