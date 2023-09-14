public class CustomProgram {
    public static void main(String[] args) throws Exception {
        // reads the provided customPage.html into list
        Scanner in = new Scanner(new File("customPage.html"));
        ArrayList<String> list = new ArrayList<>();
        while (in.hasNextLine())
            list.add(in.nextLine());


        // update list to reflect changes requested through command line args
        // TODO: Complete this section
        String name = null;
        if (args.length > 0)
            for (String arg : args[0].split("&")) {
                String[] keyValuePair = arg.split("=");
                switch (keyValuePair[0]) {
                    case "name":
                        try {
                            name = keyValuePair[1];
                        } catch (Exception e) {
                            name = null;
                        }
                        // TODO: when a greeting is selected (below), this
                        // arguments's value should be displayed in that greeting
                        break;
                    case "background":
                        if (keyValuePair[1].equals("Dark"))
                            for (int i = 0; i < list.size(); i++) {
                                if (list.get(i).contains("background-color:white")) {
                                    list.set(i, "background-color:black");
                                }
                                if (list.get(i).contains("color:black")) {
                                    list.set(i, "color:white");
                                }

                            }
                        // TODO: when background="Dark", the body's color should be
                        // set to white and it's background-color should be set to
                        // black (the opposite of how they are set for "Light" by
                        // default.
                        break;
                    case "Greeting":
                        if (keyValuePair[1].equals("true")) {
                            String greeting = "Welcome Stranger";
                            if (name != null) {
                                greeting = greeting.replace("Stranger", name);
                                list.add(1, "<h1>" + greeting + "</h1>");
                            }
                        }
                        // TODO: when this argument is present and =true, an <h1>
                        // element containing the text "Welcome Stranger" should
                        // be inserted as the first element within the body.  If
                        // a non-empty-string name is provided (see above), that
                        // name should be used in place of the word Stranger in
                        // this greeting.
                        break;
                    case "SuppressOptions":
                        if (keyValuePair[1].equals("true")) {
                            for (int i = 0; i < list.size(); i++) {
                                if (list.get(i).contains("Page Custpmization Options")) {
                                    list.remove(i);
                                    while (!list.get(i).contains("</ul>")) {
                                        list.remove(i);
                                    }
                                    list.remove(i);
                                }
                            }
                        }
                        // TODO: when this argument is present and =true, the
                        // customization controls should be removed from the page.
                        // Everything from and including the <h1> label through the
                        // final </ul> should be omitted to accomplish this.
                        break;
                }
            }

        // print the resulting html out to system.out (standard out)
        for (String line : list)
            System.out.println(line);
    }
}
