public class Main {
    public static void main(String[] args){
        MazeGenerator maze = new MazeGenerator(20,10);

        maze.generateMaze();
        maze.solveMaze();
        maze.display();

    }
}
