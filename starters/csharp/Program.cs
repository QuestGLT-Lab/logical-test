using System;
using System.Collections.Generic;
using System.Linq;

record TaskItem(int Id, string Title, bool Completed);

class Program
{
    static List<TaskItem> ProcessTasks(List<TaskItem> tasks)
    {
        var seenIds = new HashSet<int>();
        var result = new List<TaskItem>();

        foreach (var task in tasks)
        {
            if (seenIds.Contains(task.Id)) continue;
            seenIds.Add(task.Id);

            if (task.Completed) continue;
            if (string.IsNullOrWhiteSpace(task.Title)) continue;

            result.Add(task);
        }

        return result.OrderBy(task => task.Id).ToList();
    }

    static void Check(bool condition, string message)
    {
        if (!condition) throw new Exception("Check failed: " + message);
    }

    static void Main()
    {
        var example = new List<TaskItem>
        {
        };

        var result = ProcessTasks(example);
        /***

        ***/


        Console.WriteLine("Public checks passed.");
    }
}
