package com.indivaragroup.activity.todo;

import com.indivaragroup.activity.todo.dto.TaskDTO;
import com.indivaragroup.activity.todo.model.*;
import com.indivaragroup.activity.todo.service.TodoService;

import java.util.ArrayList;
import java.util.Scanner;

public class ToDo {
    public void printTaskDetail(TaskDTO dto) {
        System.out.println("\n=======================================================");
        System.out.println("Task ID        : " + dto.taskId);
        System.out.println("Project        : " + dto.project);
        System.out.println("Title          : " + dto.title);
        System.out.println("Description    : " + dto.description);
        System.out.println("Assignee       : " + dto.assigneeName);
        System.out.println("Priority       : " + dto.priority);
        System.out.println("Status         : " + dto.status);
        System.out.println("Start Date     : " + dto.startDate);
        System.out.println("Due Date       : " + dto.dueDate + " (SLA: " + (dto.isOverdue ? "OVERDUE/TELAT" : "AMAN") + ")");
        System.out.println("Estimated Hour : " + dto.estimatedHour + " Jam");
        System.out.println("Actual Hour    : " + dto.actualHour + " Jam");
        System.out.println("Weight         : " + dto.weight);
        System.out.println("Progress %     : " + dto.progress + " %");
        System.out.println("Reviewer       : " + dto.reviewerName);
        System.out.println("Created By     : " + dto.createdByName);

        System.out.println("\n  -- DAFTAR SUB-TASK --");
        if (dto.subtaskDetails.size() == 0) {
            System.out.println("     (Tidak ada sub-task, progress mengikuti status utama)");
        } else {
            for (int i = 0; i < dto.subtaskDetails.size(); i++) {
                System.out.println("     " + (i + 1) + ". " + dto.subtaskDetails.get(i));
            }
        }
        System.out.println("=======================================================");
    }

    public void start(){
        TodoService service = new TodoService();
        ArrayList<Task> databaseTask = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);

        // DATA DUMMY
        User dAdmin = new User("Pak Budi", UserRole.adminPm);
        User dDanu = new User("Danu", UserRole.assignee);
        User dDina = new User("Dina", UserRole.reviewer);

        Task task1 = new Task(
                "T-01",
                "Project X", "Setup Server",
                "Install OS Ubuntu",
                "2026-05-01", "2026-05-15",
                dDanu,
                dDina,
                dAdmin,
                TaskPriority.high,
                10.0,
                20.0
        );
        task1.status = TaskStatus.inProgress;
        task1.actualHour = 15.0;

        Task task2 = new Task("T-02",
                "Project X",
                "Database Design",
                "Membuat ERD",
                "2026-05-10",
                "2026-05-25",
                dDanu,
                dDina,
                dAdmin,
                TaskPriority.medium,
                8.0,
                30.0
        );
        task2.status = TaskStatus.readyReview;

        Task task3 = new Task(
                "T-03",
                "Project Y",
                "API Login",
                "Auth JWT",
                "2026-05-18",
                "2026-05-25",
                dDanu,
                dDina,
                dAdmin,
                TaskPriority.high,
                15.0,
                30.0
        );
        task3.status = TaskStatus.open;
        Subtask st1 = new Subtask("Desain JWT Payload");
        st1.isDone = true; // Selesai
        Subtask st2 = new Subtask("Enkripsi Password");  // Belum
        task3.subtasks.add(st1);
        task3.subtasks.add(st2);

        databaseTask.add(task1); databaseTask.add(task2); databaseTask.add(task3);

        String currentDate = "2026-05-20";
        boolean programRunning = true;

        while (programRunning) {
            System.out.println("\n=======================================================");
            System.out.println("LOGIN SISTEM TO-DO LIST");
            System.out.println("=======================================================");
            System.out.println("1. " + UserRole.adminPm);
            System.out.println("2. " + UserRole.teamLead);
            System.out.println("3. " + UserRole.assignee);
            System.out.println("4. " + UserRole.reviewer);
            System.out.println("5. Keluar Aplikasi");
            System.out.print("Pilih Role Anda (1-5): ");

            int roleChoice = Integer.parseInt(scanner.nextLine());

            if (roleChoice == 5) {
                programRunning = false;
                break;
            }

            System.out.print("Masukkan Nama Anda: ");
            String loginName = scanner.nextLine();

            User loggedInUser = null;
            if (roleChoice == 1) loggedInUser = new User(loginName, UserRole.adminPm);
            else if (roleChoice == 2) loggedInUser = new User(loginName, UserRole.teamLead);
            else if (roleChoice == 3) loggedInUser = new User(loginName, UserRole.assignee);
            else if (roleChoice == 4) loggedInUser = new User(loginName, UserRole.reviewer);

            boolean userSession = true;

            while (userSession) {
                System.out.println("\n--- MAIN MENU (" + loggedInUser.name + " - " + loggedInUser.role + ") ---");

                if (loggedInUser.role.equals(UserRole.adminPm) || loggedInUser.role.equals(UserRole.teamLead)) {
                    System.out.println("1. Buat Task Baru");
                    System.out.println("2. Lihat Dashboard (Workload & Progress)");
                    System.out.println("3. Lihat Detail Informasi Seluruh Task");
                    System.out.println("4. Logout");
                    System.out.print("Pilih: ");
                    String action = scanner.nextLine();

                    if (action.equals("1")) {
                        System.out.print("Judul Task     : "); String inputTitle = scanner.nextLine();
                        System.out.print("Estimasi (Jam) : "); double inputEst = Double.parseDouble(scanner.nextLine());
                        System.out.print("Bobot (1-100)  : "); double inputWeight = Double.parseDouble(scanner.nextLine());
                        System.out.print("Due Date (YYYY-MM-DD): "); String inputDueDate = scanner.nextLine();
                        System.out.print("Nama Assignee / PIC : "); String inputAssignee = scanner.nextLine();
                        System.out.print("Nama Reviewer       : "); String inputReviewer = scanner.nextLine();

                        if (!service.isWorkloadSafe(databaseTask, inputAssignee, inputEst)) {
                            System.out.println("Beban Kerja " + inputAssignee + " Melebihi Batas 40 Jam!");
                            continue;
                        }

                        User newAssignee = new User(inputAssignee, UserRole.assignee);
                        User newReviewer = new User(inputReviewer, UserRole.reviewer);
                        String newId = "T-" + (databaseTask.size() + 1);

                        Task newTask = new Task(
                                newId,
                                "Project Umum",
                                inputTitle,
                                "Task Deskripsi",
                                currentDate,
                                inputDueDate,
                                newAssignee,
                                newReviewer,
                                loggedInUser,
                                TaskPriority.medium,
                                inputEst, inputWeight
                        );
                        databaseTask.add(newTask);
                        System.out.println("[SUKSES] Task ditambahkan!");

                    } else if (action.equals("2")) {
                        System.out.println("\nTotal Progress Proyek: " + service.getProjectProgress(databaseTask) + " %");
                        ArrayList<String> checked = new ArrayList<>();
                        for (int i = 0; i < databaseTask.size(); i++) {
                            String asgName = databaseTask.get(i).assignee.name;
                            if (!checked.contains(asgName)) {
                                System.out.println("- Workload Aktif " + asgName + " : " + service.getWorkload(databaseTask, asgName) + " Jam");
                                checked.add(asgName);
                            }
                        }
                    } else if (action.equals("3")) {
                        for (int i = 0; i < databaseTask.size(); i++) {
                            printTaskDetail(service.generateReport(databaseTask.get(i), currentDate));
                        }
                    } else if (action.equals("4")) {
                        userSession = false;
                    }

                } else if (loggedInUser.role.equals(UserRole.assignee)) {
                    System.out.println("1. Lihat Pekerjaan Saya");
                    System.out.println("2. Tambah / Centang Sub-Task Selesai");
                    System.out.println("3. Isi Aktual Jam Kerja (Clock Start/Stop Manual)");
                    System.out.println("4. Ubah Status Utama (Open/In Progress/Ready Review)");
                    System.out.println("5. Logout");
                    System.out.print("Pilih: ");

                    String action = scanner.nextLine();
                    if (action.equals("1")) {
                        for (int i = 0; i < databaseTask.size(); i++) {
                            if (databaseTask.get(i).assignee.name.equalsIgnoreCase(loggedInUser.name)) {
                                System.out.println("\n==== INDEKS TASK : [" + i + "] ====");
                                printTaskDetail(service.generateReport(databaseTask.get(i), currentDate));
                            }
                        }
                    } else if (action.equals("2")) {
                        System.out.print("Masukkan Indeks Task: ");
                        int idx = Integer.parseInt(scanner.nextLine());
                        Task myTask = databaseTask.get(idx);

                        if (myTask.assignee.name.equalsIgnoreCase(loggedInUser.name)) {
                            System.out.println("1. Tambah Sub-Task Baru | 2. Tandai Sub-Task Selesai");
                            System.out.print("Pilih: ");
                            String subAct = scanner.nextLine();

                            if (subAct.equals("1")) {
                                System.out.print("Ketik Nama Subtask: ");
                                myTask.subtasks.add(new Subtask(scanner.nextLine()));
                                System.out.println("[SUKSES] Subtask ditambah.");
                            } else if (subAct.equals("2")) {
                                System.out.print("Masukkan Nomor Subtask (Bukan indeks): ");
                                int subIdx = Integer.parseInt(scanner.nextLine()) - 1;
                                myTask.subtasks.get(subIdx).isDone = true;
                                System.out.println("[SUKSES] Subtask ditandai selesai.");
                            }
                        }
                    } else if (action.equals("3")) {
                        System.out.print("Masukkan Indeks Task: ");
                        int idx = Integer.parseInt(scanner.nextLine());
                        System.out.print("Masukkan Total Jam Aktual: ");
                        databaseTask.get(idx).actualHour = Double.parseDouble(scanner.nextLine());
                        System.out.println("[SUKSES] Jam disimpan");
                    } else if (action.equals("4")) {
                        System.out.print("Masukkan Indeks Task: ");
                        int idx = Integer.parseInt(scanner.nextLine());
                        System.out.println("Pilih Status Baru: 1. IN_PROGRESS | 2. READY_REVIEW");
                        String stat = scanner.nextLine();
                        if (stat.equals("1")) databaseTask.get(idx).status = TaskStatus.inProgress;
                        else if (stat.equals("2")) databaseTask.get(idx).status = TaskStatus.readyReview;
                        System.out.println("[SUKSES] Status berubah.");
                    } else if (action.equals("5")) {
                        userSession = false;
                    }

                } else if (loggedInUser.role.equals(UserRole.reviewer)) {
                    System.out.println("1. Lihat Daftar Antrean Review (Ready Review)");
                    System.out.println("2. Approve Task Menjadi DONE");
                    System.out.println("3. Logout");
                    System.out.print("Pilih: ");

                    String action = scanner.nextLine();
                    if (action.equals("1")) {
                        for (int i = 0; i < databaseTask.size(); i++) {
                            Task t = databaseTask.get(i);
                            if (t.reviewer.name.equalsIgnoreCase(loggedInUser.name) && t.status.equals(TaskStatus.readyReview)) {
                                System.out.println("\n==== INDEKS TASK : [" + i + "] ====");
                                printTaskDetail(service.generateReport(t, currentDate));
                            }
                        }
                    } else if (action.equals("2")) {
                        System.out.print("Ketik Indeks Task untuk di-Approve: ");
                        int idx = Integer.parseInt(scanner.nextLine());

                        if (service.approveToDone(databaseTask.get(idx), loggedInUser)) {
                            System.out.println("Task diapprove menjadi DONE.");
                        } else {
                            System.out.println("[GAGAL] Anda tidak memiliki wewenang untuk task ini!");
                        }
                    } else if (action.equals("3")) {
                        userSession = false;
                    }
                }
            }
        }
    }
}