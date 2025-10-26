export type Task = {
  id: number;
  title: string;
  completed: boolean;
};

export function processTasks(tasks: Task[]): Task[] {
  const seenIds = new Set<number>();
  const result: Task[] = [];

  /***
   * 
   * 
   * 
   */

  return result.sort((a, b) => a.id - b.id);
}
