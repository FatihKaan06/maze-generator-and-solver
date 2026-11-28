import java.util.*;
public class MazeGenerator {
    Cell[][] grid;
    int width;
    int length;
    int x,y;

    public class Cell{
        int x;
        int y;
        boolean[] walls = {true,true,true,true};
        boolean visited = false;
        boolean isPath = false;

        Cell(int x, int y){
            this.x = x;
            this.y = y;
        }
    }

    MazeGenerator(int width, int length){
        this.width = width;
        this.length = length;
        this.grid = new Cell[length][width]; // This line allocates for grid;

        for(int i=0; i<grid.length; i++){ // this line make cell each grid's index;
            for(int j=0; j<grid[i].length; j++){
                grid[i][j] = new Cell(i,j);
            }
        }
        grid[0][0].walls[1] = false;
        grid[length-1][width-1].walls[3] = false;
    }

    public void generateMaze(){
        Stack<Cell> stack = new Stack<>();
        Random random = new Random();

        Cell start = grid[0][0];
        start.visited = true;
        stack.push(start);

        while (!stack.isEmpty()){
            Cell current = stack.pop();

            List<Cell> unVisitedCells = getUnVisitedCell(current);

            if(!unVisitedCells.isEmpty()){
                stack.push(current);
                int randomCell = random.nextInt(unVisitedCells.size());

                Cell chosen = unVisitedCells.get(randomCell);
                stack.push(chosen);
                chosen.visited = true;
                removeWalls(current, chosen);
            }
        }
    }
    public void removeWalls(Cell current, Cell chosen){

        int xDiff = current.x - chosen.x;
        if(xDiff == 1 ){
            current.walls[1] = false;
            chosen.walls[3] = false;
        }
        if(xDiff == -1 ){
            current.walls[3] = false;
            chosen.walls[1] = false;
        }

        int yDiff = current.y - chosen.y;
        if(yDiff == 1 ){
            current.walls[0] = false;
            chosen.walls[2] = false;
        }
        if(yDiff == -1 ){
            current.walls[2] = false;
            chosen.walls[0] = false;
        }

    }
    public List<Cell> getUnVisitedCell(Cell current){
        List<Cell> neighbors = new ArrayList<>();
        int x = current.x;
        int y = current.y;
        // must be fixed;
        if(y>0 && !grid[x][y - 1].visited ){
            neighbors.add(grid[x][y-1]);
        }
        if(y < width - 1 && !grid[x][y+1].visited){
            neighbors.add(grid[x][y+1]);
        }
        if(x > 0 && !grid[x - 1][y].visited){
            neighbors.add(grid[x-1][y]);
        }
        if(x < length - 1 && !grid[x + 1][y].visited){
            neighbors.add(grid[x + 1][y]);
        }
        return neighbors;
    }

    public void solveMaze(){
        Stack<Cell> stack = new Stack<>();
        Random random = new Random();

        for(int i =0; i<grid.length; i++){
            for(int j=0; j<grid[i].length; j++){
                grid[i][j].visited = false;
                grid[i][j].isPath = false;
            }
        }

        Cell start = grid[0][0];
        start.visited = true;
        start.isPath = true;
        stack.push(start);

        Cell target = grid[length-1][width-1];

        while(!stack.isEmpty() && !target.visited){
            Cell current = stack.peek();
            List<Cell> accessibleCell = getAccessibleCells(current);

            if(accessibleCell.isEmpty()){
                stack.pop();
            }else{
                int randomSelect = random.nextInt(accessibleCell.size());
                Cell chosen = accessibleCell.get(randomSelect);
                chosen.visited = true;
                stack.push(chosen);
            }
        }
        for(Cell cell: stack){
            cell.isPath = true;
        }
    }

    public List<Cell> getAccessibleCells(Cell current){
        int x = current.x;
        int y = current.y;
        List<Cell> getAccessibleCells = new ArrayList<>();
        if(y>0 && !grid[x][y].walls[0] && !grid[x][y - 1].visited){
            getAccessibleCells.add(grid[x][y - 1]);
        }
        if(y < width-1 && !grid[x][y].walls[2] && !grid[x][y + 1].visited){
            getAccessibleCells.add(grid[x][y + 1]);
        }
        if(x > 0 && !grid[x][y].walls[1] && !grid[x - 1][y].visited){
            getAccessibleCells.add(grid[x - 1][y]);
        }
        if(x < length-1 && !grid[x][y].walls[3] && !grid[x + 1][y].visited){
            getAccessibleCells.add(grid[x + 1][y]);
        }
        return getAccessibleCells;
    }

    public void display() {
        // ANSI Renk Kodları
        final String ANSI_RESET = "\u001B[0m";
        final String ANSI_GREEN = "\u001B[32m";  // Yolu yeşil yapmak için
        final String ANSI_RED = "\u001B[31m";    // Alternatif olarak kırmızı isterseniz (kullanılmadı)

        for (int i = 0; i < length; i++) {

            // 1. AŞAMA: Her hücrenin ÜST (Top -> walls[1]) duvarını çiz
            for (int j = 0; j < width; j++) {
                System.out.print("+");
                if (grid[i][j].walls[1]) {
                    System.out.print("---");
                } else {
                    System.out.print("   ");
                }
            }
            System.out.println("+");

            // 2. AŞAMA: Her hücrenin SOL (Left -> walls[0]) duvarını ve İÇ kısmını çiz
            for (int j = 0; j < width; j++) {
                if (grid[i][j].walls[0]) {
                    System.out.print("|");
                } else {
                    System.out.print(" ");
                }

                // Hücre çözüm yolundaysa ortasına RENKLİ yıldız koy
                if (grid[i][j].isPath) {
                    System.out.print(" " + ANSI_GREEN + "*" + ANSI_RESET + " ");
                } else {
                    System.out.print("   ");
                }
            }
            // En sağdaki hücrenin SAĞ (Right -> walls[2]) duvarını çiz ve alt satıra geç
            if (grid[i][width - 1].walls[2]) {
                System.out.println("|");
            } else {
                System.out.println(" ");
            }
        }

        // 3. AŞAMA: Labirentin en ALT (Bottom -> walls[3]) duvarını çiz
        for (int j = 0; j < width; j++) {
            System.out.print("+");
            if (grid[length - 1][j].walls[3]) {
                System.out.print("---");
            } else {
                System.out.print("   ");
            }
        }
        System.out.println("+");
    }
}
