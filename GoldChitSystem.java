import java.util.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.io.*;
import java.nio.file.*;

class Admin {
int adminId;
String adminName;
String username;
String password;
String email;
String phoneNumber;
String role;
boolean activeStatus;
}
class Scheme {
int schemeId;
String schemeName;
double monthlyAmount;
int durationMonths;
String schemeType;
double makingCharges;
double meltingLoss;
boolean schemeStatus;
}
class Customer {
int customerId;
String customerName;
String phoneNumber;
String address;
String email;
int schemeId;
double totalPaidAmount;
String chitStatus;
}
class Payment {
int paymentId;
int customerId;
int schemeId;
double paymentAmount;
String paymentDate;
String paymentMethod;
double penaltyAmount;
String paymentStatus;
}
class Invoice {
int invoiceId;
int customerId;
double goldWeight;
double goldRate;
double goldAmount;
double makingCharges;
double gst;
double totalAmount;
}
class Receipt {
int receiptId;
int invoiceId;
int customerId;
double paidAmount;
String paymentDate;
String paymentMethod;
String receiptStatus;
String generatedBy;
}
/* ================= ENHANCED FILE STORAGE MANAGER WITH SEPARATE FILES FOR EACH ENTITY ================= */
class FileStorage {
    private static final String DATA_DIR = "data";
    private static final String CUSTOMER_DIR = "data/customers";
    private static final String SCHEME_DIR = "data/schemes";
    private static final String PAYMENT_DIR = "data/payments";
    private static final String CREDIT_DIR = "data/credit";
    private static final String OFFER_DIR = "data/offers";
    private static final String GIFT_DIR = "data/gifts";
    private static final String REDEEMED_DIR = "data/redeemed";
    private static final String COMPLETION_DIR = "data/completions";
    private static final String RATING_DIR = "data/ratings";
    private static final String INVOICE_DIR = "txt_invoices";
    private static final String RECEIPT_DIR = "txt_receipts";
    
    static {
        // Create all necessary directories
        try {
            Files.createDirectories(Paths.get(DATA_DIR));
            Files.createDirectories(Paths.get(CUSTOMER_DIR));
            Files.createDirectories(Paths.get(SCHEME_DIR));
            Files.createDirectories(Paths.get(PAYMENT_DIR));
            Files.createDirectories(Paths.get(CREDIT_DIR));
            Files.createDirectories(Paths.get(OFFER_DIR));
            Files.createDirectories(Paths.get(GIFT_DIR));
            Files.createDirectories(Paths.get(REDEEMED_DIR));
            Files.createDirectories(Paths.get(COMPLETION_DIR));
            Files.createDirectories(Paths.get(RATING_DIR));
            Files.createDirectories(Paths.get(INVOICE_DIR));
            Files.createDirectories(Paths.get(RECEIPT_DIR));
        } catch (IOException e) {
            System.out.println("Error creating data directories: " + e.getMessage());
        }
    }
    
    // Save ArrayList to file
    static void saveToFile(String filename, ArrayList<String> data) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(DATA_DIR + "/" + filename))) {
            for (String line : data) {
                writer.println(line);
            }
        } catch (IOException e) {
            System.out.println("Error saving to file " + filename + ": " + e.getMessage());
        }
    }
    
    // Load ArrayList from file
    static void loadFromFile(String filename, ArrayList<String> data) {
        data.clear();
        File file = new File(DATA_DIR + "/" + filename);
        if (!file.exists()) return;
        
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                data.add(line);
            }
        } catch (IOException e) {
            System.out.println("Error loading from file " + filename + ": " + e.getMessage());
        }
    }
    
    // Save double value to file
    static void saveDouble(String filename, double value) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(DATA_DIR + "/" + filename))) {
            writer.println(value);
        } catch (IOException e) {
            System.out.println("Error saving double to file: " + e.getMessage());
        }
    }
    
    // Load double value from file
    static double loadDouble(String filename, double defaultValue) {
        File file = new File(DATA_DIR + "/" + filename);
        if (!file.exists()) return defaultValue;
        
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            return Double.parseDouble(reader.readLine());
        } catch (IOException | NumberFormatException e) {
            return defaultValue;
        }
    }
    
    // ================= NEW: SEPARATE CUSTOMER FILE METHODS =================
    static void saveCustomerToFile(String customerId, String customerData) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(CUSTOMER_DIR + "/customer_" + customerId + ".txt"))) {
            writer.println(customerData);
        } catch (IOException e) {
            System.out.println("Error saving customer file: " + e.getMessage());
        }
    }
    
    static String loadCustomerFromFile(String customerId) {
        File file = new File(CUSTOMER_DIR + "/customer_" + customerId + ".txt");
        if (!file.exists()) return null;
        
        StringBuilder content = new StringBuilder();
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                content.append(line).append("\n");
            }
        } catch (IOException e) {
            System.out.println("Error loading customer file: " + e.getMessage());
            return null;
        }
        return content.toString();
    }
    
    static void saveAllCustomersToMaster() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(CUSTOMER_DIR + "/all_customers_master.txt"))) {
            for (int i = 0; i < CustomerAccountStorage.customerId.size(); i++) {
                writer.println(CustomerAccountStorage.customerId.get(i) + "|" +
                              CustomerAccountStorage.name.get(i) + "|" +
                              CustomerAccountStorage.phone.get(i) + "|" +
                              CustomerAccountStorage.email.get(i) + "|" +
                              CustomerAccountStorage.address.get(i) + "|" +
                              CustomerAccountStorage.username.get(i) + "|" +
                              CustomerAccountStorage.password.get(i) + "|" +
                              CustomerAccountStorage.age.get(i) + "|" +
                              CustomerAccountStorage.monthlyIncome.get(i));
                // Save individual customer file
                String customerData = "Customer ID: " + CustomerAccountStorage.customerId.get(i) + "\n" +
                                     "Name: " + CustomerAccountStorage.name.get(i) + "\n" +
                                     "Phone: " + CustomerAccountStorage.phone.get(i) + "\n" +
                                     "Email: " + CustomerAccountStorage.email.get(i) + "\n" +
                                     "Address: " + CustomerAccountStorage.address.get(i) + "\n" +
                                     "Username: " + CustomerAccountStorage.username.get(i) + "\n" +
                                     "Age: " + CustomerAccountStorage.age.get(i) + "\n" +
                                     "Monthly Income: ₹" + CustomerAccountStorage.monthlyIncome.get(i) + "\n" +
                                     "Registration Date: " + LocalDate.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy"));
                saveCustomerToFile(CustomerAccountStorage.customerId.get(i), customerData);
            }
        } catch (IOException e) {
            System.out.println("Error saving customers master file: " + e.getMessage());
        }
    }
    
    static void loadAllCustomersFromMaster() {
        File file = new File(CUSTOMER_DIR + "/all_customers_master.txt");
        if (!file.exists()) return;
        
        CustomerAccountStorage.customerId.clear();
        CustomerAccountStorage.name.clear();
        CustomerAccountStorage.phone.clear();
        CustomerAccountStorage.email.clear();
        CustomerAccountStorage.address.clear();
        CustomerAccountStorage.username.clear();
        CustomerAccountStorage.password.clear();
        CustomerAccountStorage.age.clear();
        CustomerAccountStorage.monthlyIncome.clear();
        
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length >= 9) {
                    CustomerAccountStorage.customerId.add(parts[0]);
                    CustomerAccountStorage.name.add(parts[1]);
                    CustomerAccountStorage.phone.add(parts[2]);
                    CustomerAccountStorage.email.add(parts[3]);
                    CustomerAccountStorage.address.add(parts[4]);
                    CustomerAccountStorage.username.add(parts[5]);
                    CustomerAccountStorage.password.add(parts[6]);
                    CustomerAccountStorage.age.add(parts[7]);
                    CustomerAccountStorage.monthlyIncome.add(parts[8]);
                }
            }
        } catch (IOException e) {
            System.out.println("Error loading customers master file: " + e.getMessage());
        }
    }
    
    // ================= NEW: SEPARATE SCHEME FILE METHODS =================
    static void saveSchemeToFile(String schemeId, String schemeData) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(SCHEME_DIR + "/scheme_" + schemeId + ".txt"))) {
            writer.println(schemeData);
        } catch (IOException e) {
            System.out.println("Error saving scheme file: " + e.getMessage());
        }
    }
    
    static void saveAllSchemesToMaster() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(SCHEME_DIR + "/all_schemes_master.txt"))) {
            for (int i = 0; i < SchemeStorage.schemeId.size(); i++) {
                writer.println(SchemeStorage.schemeId.get(i) + "|" +
                              SchemeStorage.schemeName.get(i) + "|" +
                              SchemeStorage.schemeType.get(i) + "|" +
                              SchemeStorage.duration.get(i) + "|" +
                              SchemeStorage.monthlyAmount.get(i) + "|" +
                              SchemeStorage.minAmount.get(i) + "|" +
                              SchemeStorage.maxAmount.get(i) + "|" +
                              SchemeStorage.date.get(i) + "|" +
                              SchemeStorage.status.get(i) + "|" +
                              SchemeStorage.reason.get(i));
                
                String schemeData = "Scheme ID: " + SchemeStorage.schemeId.get(i) + "\n" +
                                   "Scheme Name: " + SchemeStorage.schemeName.get(i) + "\n" +
                                   "Scheme Type: " + SchemeStorage.schemeType.get(i) + "\n" +
                                   "Duration: " + SchemeStorage.duration.get(i) + " months\n" +
                                   "Monthly Amount: ₹" + SchemeStorage.monthlyAmount.get(i) + "\n" +
                                   "Min Amount: ₹" + SchemeStorage.minAmount.get(i) + "\n" +
                                   "Max Amount: ₹" + SchemeStorage.maxAmount.get(i) + "\n" +
                                   "Start Date: " + SchemeStorage.date.get(i) + "\n" +
                                   "Status: " + SchemeStorage.status.get(i) + "\n" +
                                   "Reason: " + SchemeStorage.reason.get(i) + "\n" +
                                   "Created Date: " + LocalDate.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy"));
                saveSchemeToFile(SchemeStorage.schemeId.get(i), schemeData);
            }
        } catch (IOException e) {
            System.out.println("Error saving schemes master file: " + e.getMessage());
        }
    }
    
    static void loadAllSchemesFromMaster() {
        File file = new File(SCHEME_DIR + "/all_schemes_master.txt");
        if (!file.exists()) return;
        
        SchemeStorage.schemeId.clear();
        SchemeStorage.schemeName.clear();
        SchemeStorage.schemeType.clear();
        SchemeStorage.duration.clear();
        SchemeStorage.monthlyAmount.clear();
        SchemeStorage.minAmount.clear();
        SchemeStorage.maxAmount.clear();
        SchemeStorage.date.clear();
        SchemeStorage.status.clear();
        SchemeStorage.reason.clear();
        
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length >= 10) {
                    SchemeStorage.schemeId.add(parts[0]);
                    SchemeStorage.schemeName.add(parts[1]);
                    SchemeStorage.schemeType.add(parts[2]);
                    SchemeStorage.duration.add(parts[3]);
                    SchemeStorage.monthlyAmount.add(parts[4]);
                    SchemeStorage.minAmount.add(parts[5]);
                    SchemeStorage.maxAmount.add(parts[6]);
                    SchemeStorage.date.add(parts[7]);
                    SchemeStorage.status.add(parts[8]);
                    SchemeStorage.reason.add(parts[9]);
                }
            }
        } catch (IOException e) {
            System.out.println("Error loading schemes master file: " + e.getMessage());
        }
    }
    
    // ================= NEW: SEPARATE PAYMENT FILE METHODS =================
    static void savePaymentToFile(String paymentId, String paymentData) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(PAYMENT_DIR + "/payment_" + paymentId + ".txt"))) {
            writer.println(paymentData);
        } catch (IOException e) {
            System.out.println("Error saving payment file: " + e.getMessage());
        }
    }
    
    static void saveAllPaymentsToMaster() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(PAYMENT_DIR + "/all_payments_master.txt"))) {
            for (int i = 0; i < PaymentStorage.customerId.size(); i++) {
                String paymentId = "PAY" + System.currentTimeMillis() + i;
                writer.println(paymentId + "|" +
                              PaymentStorage.customerId.get(i) + "|" +
                              PaymentStorage.customerName.get(i) + "|" +
                              PaymentStorage.schemeId.get(i) + "|" +
                              PaymentStorage.paymentAmount.get(i) + "|" +
                              PaymentStorage.paymentMethod.get(i) + "|" +
                              PaymentStorage.paymentDate.get(i));
                
                String paymentData = "Payment ID: " + paymentId + "\n" +
                                    "Customer ID: " + PaymentStorage.customerId.get(i) + "\n" +
                                    "Customer Name: " + PaymentStorage.customerName.get(i) + "\n" +
                                    "Scheme ID: " + PaymentStorage.schemeId.get(i) + "\n" +
                                    "Payment Amount: ₹" + PaymentStorage.paymentAmount.get(i) + "\n" +
                                    "Payment Method: " + PaymentStorage.paymentMethod.get(i) + "\n" +
                                    "Payment Date: " + PaymentStorage.paymentDate.get(i) + "\n" +
                                    "Payment Status: SUCCESSFUL\n" +
                                    "Transaction Date: " + LocalDate.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy"));
                savePaymentToFile(paymentId, paymentData);
            }
        } catch (IOException e) {
            System.out.println("Error saving payments master file: " + e.getMessage());
        }
    }
    
    static void loadAllPaymentsFromMaster() {
        File file = new File(PAYMENT_DIR + "/all_payments_master.txt");
        if (!file.exists()) return;
        
        PaymentStorage.customerId.clear();
        PaymentStorage.customerName.clear();
        PaymentStorage.schemeId.clear();
        PaymentStorage.paymentAmount.clear();
        PaymentStorage.paymentMethod.clear();
        PaymentStorage.paymentDate.clear();
        
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length >= 7) {
                    PaymentStorage.customerId.add(parts[1]);
                    PaymentStorage.customerName.add(parts[2]);
                    PaymentStorage.schemeId.add(parts[3]);
                    PaymentStorage.paymentAmount.add(parts[4]);
                    PaymentStorage.paymentMethod.add(parts[5]);
                    PaymentStorage.paymentDate.add(parts[6]);
                }
            }
        } catch (IOException e) {
            System.out.println("Error loading payments master file: " + e.getMessage());
        }
    }
    
    // ================= NEW: SEPARATE CREDIT SCORE FILE METHODS =================
    static void saveCreditScoreToFile(String customerId, String creditData) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(CREDIT_DIR + "/credit_" + customerId + ".txt"))) {
            writer.println(creditData);
        } catch (IOException e) {
            System.out.println("Error saving credit file: " + e.getMessage());
        }
    }
    
    static void saveAllCreditScoresToMaster() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(CREDIT_DIR + "/all_credit_master.txt"))) {
            for (int i = 0; i < CreditScoreStorage.customerId.size(); i++) {
                writer.println(CreditScoreStorage.customerId.get(i) + "|" +
                              CreditScoreStorage.customerName.get(i) + "|" +
                              CreditScoreStorage.creditScore.get(i) + "|" +
                              CreditScoreStorage.paymentHistory.get(i) + "|" +
                              CreditScoreStorage.rating.get(i) + "|" +
                              CreditScoreStorage.totalPayments.get(i) + "|" +
                              CreditScoreStorage.latePayments.get(i) + "|" +
                              (CreditScoreStorage.creditPoints.size() > i ? CreditScoreStorage.creditPoints.get(i) : "0") + "|" +
                              (CreditScoreStorage.redeemedPoints.size() > i ? CreditScoreStorage.redeemedPoints.get(i) : "0"));
                
                String creditData = "Customer ID: " + CreditScoreStorage.customerId.get(i) + "\n" +
                                   "Customer Name: " + CreditScoreStorage.customerName.get(i) + "\n" +
                                   "Credit Score: " + CreditScoreStorage.creditScore.get(i) + "\n" +
                                   "Payment History: " + CreditScoreStorage.paymentHistory.get(i) + "\n" +
                                   "Rating: " + CreditScoreStorage.rating.get(i) + "\n" +
                                   "Total Payments: " + CreditScoreStorage.totalPayments.get(i) + "\n" +
                                   "Late Payments: " + CreditScoreStorage.latePayments.get(i) + "\n" +
                                   "Credit Points: " + (CreditScoreStorage.creditPoints.size() > i ? CreditScoreStorage.creditPoints.get(i) : "0") + "\n" +
                                   "Redeemed Points: " + (CreditScoreStorage.redeemedPoints.size() > i ? CreditScoreStorage.redeemedPoints.get(i) : "0") + "\n" +
                                   "Last Updated: " + LocalDate.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy"));
                saveCreditScoreToFile(CreditScoreStorage.customerId.get(i), creditData);
            }
        } catch (IOException e) {
            System.out.println("Error saving credit master file: " + e.getMessage());
        }
    }
    
    static void loadAllCreditScoresFromMaster() {
        File file = new File(CREDIT_DIR + "/all_credit_master.txt");
        if (!file.exists()) return;
        
        CreditScoreStorage.customerId.clear();
        CreditScoreStorage.customerName.clear();
        CreditScoreStorage.creditScore.clear();
        CreditScoreStorage.paymentHistory.clear();
        CreditScoreStorage.rating.clear();
        CreditScoreStorage.totalPayments.clear();
        CreditScoreStorage.latePayments.clear();
        CreditScoreStorage.creditPoints.clear();
        CreditScoreStorage.redeemedPoints.clear();
        
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length >= 9) {
                    CreditScoreStorage.customerId.add(parts[0]);
                    CreditScoreStorage.customerName.add(parts[1]);
                    CreditScoreStorage.creditScore.add(parts[2]);
                    CreditScoreStorage.paymentHistory.add(parts[3]);
                    CreditScoreStorage.rating.add(parts[4]);
                    CreditScoreStorage.totalPayments.add(parts[5]);
                    CreditScoreStorage.latePayments.add(parts[6]);
                    CreditScoreStorage.creditPoints.add(parts[7]);
                    CreditScoreStorage.redeemedPoints.add(parts[8]);
                }
            }
        } catch (IOException e) {
            System.out.println("Error loading credit master file: " + e.getMessage());
        }
    }
    
    // ================= NEW: SEPARATE OFFER FILE METHODS =================
    static void saveOfferToFile(String offerId, String offerData) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(OFFER_DIR + "/offer_" + offerId + ".txt"))) {
            writer.println(offerData);
        } catch (IOException e) {
            System.out.println("Error saving offer file: " + e.getMessage());
        }
    }
    
    static void saveAllOffersToMaster() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(OFFER_DIR + "/all_offers_master.txt"))) {
            for (int i = 0; i < OfferStorage.offerId.size(); i++) {
                writer.println(OfferStorage.offerId.get(i) + "|" +
                              OfferStorage.offerName.get(i) + "|" +
                              OfferStorage.offerType.get(i) + "|" +
                              OfferStorage.discountPercentage.get(i) + "|" +
                              OfferStorage.validFrom.get(i) + "|" +
                              OfferStorage.validTo.get(i) + "|" +
                              OfferStorage.applicableSchemes.get(i) + "|" +
                              OfferStorage.offerStatus.get(i));
                
                String offerData = "Offer ID: " + OfferStorage.offerId.get(i) + "\n" +
                                  "Offer Name: " + OfferStorage.offerName.get(i) + "\n" +
                                  "Offer Type: " + OfferStorage.offerType.get(i) + "\n" +
                                  "Discount: " + OfferStorage.discountPercentage.get(i) + "%\n" +
                                  "Valid From: " + OfferStorage.validFrom.get(i) + "\n" +
                                  "Valid To: " + OfferStorage.validTo.get(i) + "\n" +
                                  "Applicable Schemes: " + OfferStorage.applicableSchemes.get(i) + "\n" +
                                  "Status: " + OfferStorage.offerStatus.get(i) + "\n" +
                                  "Created Date: " + LocalDate.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy"));
                saveOfferToFile(OfferStorage.offerId.get(i), offerData);
            }
        } catch (IOException e) {
            System.out.println("Error saving offers master file: " + e.getMessage());
        }
    }
    
    static void loadAllOffersFromMaster() {
        File file = new File(OFFER_DIR + "/all_offers_master.txt");
        if (!file.exists()) return;
        
        OfferStorage.offerId.clear();
        OfferStorage.offerName.clear();
        OfferStorage.offerType.clear();
        OfferStorage.discountPercentage.clear();
        OfferStorage.validFrom.clear();
        OfferStorage.validTo.clear();
        OfferStorage.applicableSchemes.clear();
        OfferStorage.offerStatus.clear();
        
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length >= 8) {
                    OfferStorage.offerId.add(parts[0]);
                    OfferStorage.offerName.add(parts[1]);
                    OfferStorage.offerType.add(parts[2]);
                    OfferStorage.discountPercentage.add(parts[3]);
                    OfferStorage.validFrom.add(parts[4]);
                    OfferStorage.validTo.add(parts[5]);
                    OfferStorage.applicableSchemes.add(parts[6]);
                    OfferStorage.offerStatus.add(parts[7]);
                }
            }
        } catch (IOException e) {
            System.out.println("Error loading offers master file: " + e.getMessage());
        }
    }
    
    // ================= NEW: SEPARATE GIFT FILE METHODS =================
    static void saveGiftToFile(String giftId, String giftData) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(GIFT_DIR + "/gift_" + giftId + ".txt"))) {
            writer.println(giftData);
        } catch (IOException e) {
            System.out.println("Error saving gift file: " + e.getMessage());
        }
    }
    
    static void saveAllGiftsToMaster() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(GIFT_DIR + "/all_gifts_master.txt"))) {
            for (int i = 0; i < GiftStorage.giftId.size(); i++) {
                writer.println(GiftStorage.giftId.get(i) + "|" +
                              GiftStorage.giftName.get(i) + "|" +
                              GiftStorage.pointsRequired.get(i) + "|" +
                              GiftStorage.giftType.get(i) + "|" +
                              GiftStorage.giftDescription.get(i) + "|" +
                              GiftStorage.giftStatus.get(i));
                
                String giftData = "Gift ID: " + GiftStorage.giftId.get(i) + "\n" +
                                 "Gift Name: " + GiftStorage.giftName.get(i) + "\n" +
                                 "Points Required: " + GiftStorage.pointsRequired.get(i) + "\n" +
                                 "Gift Type: " + GiftStorage.giftType.get(i) + "\n" +
                                 "Description: " + GiftStorage.giftDescription.get(i) + "\n" +
                                 "Status: " + GiftStorage.giftStatus.get(i) + "\n" +
                                 "Added Date: " + LocalDate.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy"));
                saveGiftToFile(GiftStorage.giftId.get(i), giftData);
            }
        } catch (IOException e) {
            System.out.println("Error saving gifts master file: " + e.getMessage());
        }
    }
    
    static void loadAllGiftsFromMaster() {
        File file = new File(GIFT_DIR + "/all_gifts_master.txt");
        if (!file.exists()) return;
        
        GiftStorage.giftId.clear();
        GiftStorage.giftName.clear();
        GiftStorage.pointsRequired.clear();
        GiftStorage.giftType.clear();
        GiftStorage.giftDescription.clear();
        GiftStorage.giftStatus.clear();
        
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length >= 6) {
                    GiftStorage.giftId.add(parts[0]);
                    GiftStorage.giftName.add(parts[1]);
                    GiftStorage.pointsRequired.add(parts[2]);
                    GiftStorage.giftType.add(parts[3]);
                    GiftStorage.giftDescription.add(parts[4]);
                    GiftStorage.giftStatus.add(parts[5]);
                }
            }
        } catch (IOException e) {
            System.out.println("Error loading gifts master file: " + e.getMessage());
        }
    }
}

/* ================= GLOBAL SCHEME STORAGE ================= */
class SchemeStorage {
static ArrayList<String> schemeId = new ArrayList<>();
static ArrayList<String> schemeName = new ArrayList<>();
static ArrayList<String> schemeType = new ArrayList<>();
static ArrayList<String> duration = new ArrayList<>();
static ArrayList<String> monthlyAmount = new ArrayList<>();
static ArrayList<String> minAmount = new ArrayList<>();
static ArrayList<String> maxAmount = new ArrayList<>();
static ArrayList<String> date = new ArrayList<>();
static ArrayList<String> status = new ArrayList<>();
static ArrayList<String> reason = new ArrayList<>();
static double makingChargePercentage = 2.5;
static double meltingLossPercentage = 1.0;
static double goldRatePerGram = 5000.0;
}

/* ================= OFFER STORAGE ================= */
class OfferStorage {
static ArrayList<String> offerId = new ArrayList<>();
static ArrayList<String> offerName = new ArrayList<>();
static ArrayList<String> offerType = new ArrayList<>(); // "making_charge", "festival_bonus", "discount"
static ArrayList<String> discountPercentage = new ArrayList<>();
static ArrayList<String> validFrom = new ArrayList<>();
static ArrayList<String> validTo = new ArrayList<>();
static ArrayList<String> applicableSchemes = new ArrayList<>(); // comma separated scheme IDs
static ArrayList<String> offerStatus = new ArrayList<>(); // Active/Inactive
}

/* ================= CREDIT SCORE STORAGE ================= */
class CreditScoreStorage {
static ArrayList<String> customerId = new ArrayList<>();
static ArrayList<String> customerName = new ArrayList<>();
static ArrayList<String> creditScore = new ArrayList<>(); // 300-900 scale
static ArrayList<String> paymentHistory = new ArrayList<>(); // on time/late count
static ArrayList<String> rating = new ArrayList<>(); // ⭐ to ⭐⭐⭐⭐⭐
static ArrayList<String> totalPayments = new ArrayList<>();
static ArrayList<String> latePayments = new ArrayList<>();
static ArrayList<String> creditPoints = new ArrayList<>(); // Credit points for rewards
static ArrayList<String> redeemedPoints = new ArrayList<>(); // Track redeemed points
}

/* ================= GIFT STORAGE ================= */
class GiftStorage {
static ArrayList<String> giftId = new ArrayList<>();
static ArrayList<String> giftName = new ArrayList<>();
static ArrayList<String> pointsRequired = new ArrayList<>();
static ArrayList<String> giftType = new ArrayList<>(); // "voucher", "discount", "physical", "digital"
static ArrayList<String> giftDescription = new ArrayList<>();
static ArrayList<String> giftStatus = new ArrayList<>(); // Active/Inactive
static {
    // Initialize default gifts
    giftId.add("GIFT001");
    giftName.add("₹50 Shopping Voucher");
    pointsRequired.add("50");
    giftType.add("voucher");
    giftDescription.add("Get ₹50 off on your next purchase");
    giftStatus.add("Active");
    
    giftId.add("GIFT002");
    giftName.add("₹100 Discount Coupon");
    pointsRequired.add("100");
    giftType.add("discount");
    giftDescription.add("₹100 discount on making charges");
    giftStatus.add("Active");
    
    giftId.add("GIFT003");
    giftName.add("Silver Coin (2g)");
    pointsRequired.add("200");
    giftType.add("physical");
    giftDescription.add("2 gram pure silver coin");
    giftStatus.add("Active");
    
    giftId.add("GIFT004");
    giftName.add("Gold Discount (5%)");
    pointsRequired.add("300");
    giftType.add("discount");
    giftDescription.add("5% discount on gold purchase");
    giftStatus.add("Active");
    
    giftId.add("GIFT005");
    giftName.add("Free Making Charges");
    pointsRequired.add("500");
    giftType.add("discount");
    giftDescription.add("100% making charges waived off");
    giftStatus.add("Active");
}
}

/* ================= REDEEMED GIFTS STORAGE ================= */
class RedeemedGiftsStorage {
static ArrayList<String> customerId = new ArrayList<>();
static ArrayList<String> giftId = new ArrayList<>();
static ArrayList<String> giftName = new ArrayList<>();
static ArrayList<String> pointsUsed = new ArrayList<>();
static ArrayList<String> redemptionDate = new ArrayList<>();
static ArrayList<String> redemptionStatus = new ArrayList<>();
}

/* ================= CHATBOT STORAGE ================= */
class ChatbotStorage {
static ArrayList<String> questions = new ArrayList<>();
static ArrayList<String> answers = new ArrayList<>();
static {
    questions.add("how to join scheme");
    answers.add("To join a scheme: 1) Login as Customer 2) View Available Schemes 3) Click 'Join Gold Chit Scheme' 4) Enter your details and scheme information 5) Start paying installments");
    
    questions.add("gold rate");
    answers.add("Current Gold Rate: ₹" + SchemeStorage.goldRatePerGram + " per gram. You can view gold rate history in Account Officer menu.");
    
    questions.add("payment methods");
    answers.add("We accept: Cash, Card (Debit/Credit), UPI, Net Banking, and Online Payment Gateways.");
    
    questions.add("scheme types");
    answers.add("We offer two scheme types:\n- FIXED: Fixed monthly installment amount\n- FLEXIBLE: You can pay any amount between min and max limits");
    
    questions.add("penalty");
    answers.add("Late payment penalty is calculated as: Late Days × Penalty Rate per Day. Contact Account Officer for exact calculation.");
    
    questions.add("maturity");
    answers.add("After completing all installments, you can purchase gold using your total paid amount. Visit 'Purchase Gold After Maturity' option.");
    
    questions.add("refund");
    answers.add("Refunds are processed by Account Officer. Deductions may apply based on scheme terms.");
    
    questions.add("making charges");
    answers.add("Current Making Charge: " + SchemeStorage.makingChargePercentage + "% of gold value. This can be updated by Admin.");
    
    questions.add("contact support");
    answers.add("For support, contact: support@goldmanagement.com or call 1800-XXX-XXXX");
    
    questions.add("offer");
    answers.add("Check 'Special Offers' section in your menu for current promotions and discounts!");
    
    questions.add("gifts");
    answers.add("You can redeem your credit points for exciting gifts! Check 'Redeem Credit Points for Gifts' option in Customer Menu.");
    
    questions.add("credit points");
    answers.add("Credit points are earned for timely payments! On-time payment: +10 points, 1-5 days late: +5 points, 6-10 days late: +2 points, 11+ days late: -5 points.");
}
}

/* ================= SCHEME COMPLETION TRACKER ================= */
class SchemeCompletionStorage {
static ArrayList<String> customerId = new ArrayList<>();
static ArrayList<String> schemeId = new ArrayList<>();
static ArrayList<String> totalInstallments = new ArrayList<>();
static ArrayList<String> paidInstallments = new ArrayList<>();
static ArrayList<String> completionStatus = new ArrayList<>(); // "Active", "Completed"
static ArrayList<String> completionDate = new ArrayList<>();
static ArrayList<String> notified = new ArrayList<>(); // "Yes"/"No"
}

/* ================= CUSTOMER PROFILE FOR RECOMMENDATION ================= */
class CustomerProfileStorage {
static ArrayList<String> customerId = new ArrayList<>();
static ArrayList<String> age = new ArrayList<>();
static ArrayList<String> monthlyIncome = new ArrayList<>();
static ArrayList<String> budget = new ArrayList<>();
static ArrayList<String> riskTolerance = new ArrayList<>(); // "Low", "Medium", "High"
}

/* ================= SYSTEM RATINGS STORAGE ================= */
class SystemRatingStorage {
static ArrayList<String> customerId = new ArrayList<>();
static ArrayList<String> customerName = new ArrayList<>();
static ArrayList<String> rating = new ArrayList<>(); // 1-5 stars
static ArrayList<String> feedback = new ArrayList<>();
static ArrayList<String> ratingDate = new ArrayList<>();
}

class PaymentStorage {
static ArrayList<String> customerId = new ArrayList<String>();
static ArrayList<String> customerName = new ArrayList<String>();
static ArrayList<String> schemeId = new ArrayList<String>();
static ArrayList<String> paymentAmount = new ArrayList<String>();
static ArrayList<String> paymentMethod = new ArrayList<String>();
static ArrayList<String> paymentDate = new ArrayList<String>();
}
class CustomerAccountStorage {
static ArrayList<String> customerId = new ArrayList<>();
static ArrayList<String> name = new ArrayList<>();
static ArrayList<String> phone = new ArrayList<>();
static ArrayList<String> email = new ArrayList<>();
static ArrayList<String> address = new ArrayList<>();
static ArrayList<String> username = new ArrayList<>();
static ArrayList<String> password = new ArrayList<>();
static ArrayList<String> age = new ArrayList<>(); // for recommendation
static ArrayList<String> monthlyIncome = new ArrayList<>(); // for recommendation
}

/* ================= ENHANCED DATA LOAD/SAVE UTILITIES ================= */
class DataManager {
    static void loadAllData() {
        // Load using new master file methods
        FileStorage.loadAllCustomersFromMaster();
        FileStorage.loadAllSchemesFromMaster();
        FileStorage.loadAllPaymentsFromMaster();
        FileStorage.loadAllCreditScoresFromMaster();
        FileStorage.loadAllOffersFromMaster();
        FileStorage.loadAllGiftsFromMaster();
        
        // Load Settings
        SchemeStorage.makingChargePercentage = FileStorage.loadDouble("making_charge.txt", 2.5);
        SchemeStorage.meltingLossPercentage = FileStorage.loadDouble("melting_loss.txt", 1.0);
        SchemeStorage.goldRatePerGram = FileStorage.loadDouble("gold_rate.txt", 5000.0);
        
        // Load other data from old format for backward compatibility
        FileStorage.loadFromFile("completion_customer_id.txt", SchemeCompletionStorage.customerId);
        FileStorage.loadFromFile("completion_scheme_id.txt", SchemeCompletionStorage.schemeId);
        FileStorage.loadFromFile("completion_total.txt", SchemeCompletionStorage.totalInstallments);
        FileStorage.loadFromFile("completion_paid.txt", SchemeCompletionStorage.paidInstallments);
        FileStorage.loadFromFile("completion_status.txt", SchemeCompletionStorage.completionStatus);
        FileStorage.loadFromFile("completion_date.txt", SchemeCompletionStorage.completionDate);
        FileStorage.loadFromFile("completion_notified.txt", SchemeCompletionStorage.notified);
        
        FileStorage.loadFromFile("rating_customer_id.txt", SystemRatingStorage.customerId);
        FileStorage.loadFromFile("rating_customer_name.txt", SystemRatingStorage.customerName);
        FileStorage.loadFromFile("rating_value.txt", SystemRatingStorage.rating);
        FileStorage.loadFromFile("rating_feedback.txt", SystemRatingStorage.feedback);
        FileStorage.loadFromFile("rating_date.txt", SystemRatingStorage.ratingDate);
        
        FileStorage.loadFromFile("redeemed_customer_id.txt", RedeemedGiftsStorage.customerId);
        FileStorage.loadFromFile("redeemed_gift_id.txt", RedeemedGiftsStorage.giftId);
        FileStorage.loadFromFile("redeemed_gift_name.txt", RedeemedGiftsStorage.giftName);
        FileStorage.loadFromFile("redeemed_points.txt", RedeemedGiftsStorage.pointsUsed);
        FileStorage.loadFromFile("redeemed_date.txt", RedeemedGiftsStorage.redemptionDate);
        FileStorage.loadFromFile("redeemed_status.txt", RedeemedGiftsStorage.redemptionStatus);
    }
    
    static void saveAllData() {
        // Save using new master file methods
        FileStorage.saveAllCustomersToMaster();
        FileStorage.saveAllSchemesToMaster();
        FileStorage.saveAllPaymentsToMaster();
        FileStorage.saveAllCreditScoresToMaster();
        FileStorage.saveAllOffersToMaster();
        FileStorage.saveAllGiftsToMaster();
        
        // Save Settings
        FileStorage.saveDouble("making_charge.txt", SchemeStorage.makingChargePercentage);
        FileStorage.saveDouble("melting_loss.txt", SchemeStorage.meltingLossPercentage);
        FileStorage.saveDouble("gold_rate.txt", SchemeStorage.goldRatePerGram);
        
        // Save other data to old format for backward compatibility
        FileStorage.saveToFile("completion_customer_id.txt", SchemeCompletionStorage.customerId);
        FileStorage.saveToFile("completion_scheme_id.txt", SchemeCompletionStorage.schemeId);
        FileStorage.saveToFile("completion_total.txt", SchemeCompletionStorage.totalInstallments);
        FileStorage.saveToFile("completion_paid.txt", SchemeCompletionStorage.paidInstallments);
        FileStorage.saveToFile("completion_status.txt", SchemeCompletionStorage.completionStatus);
        FileStorage.saveToFile("completion_date.txt", SchemeCompletionStorage.completionDate);
        FileStorage.saveToFile("completion_notified.txt", SchemeCompletionStorage.notified);
        
        FileStorage.saveToFile("rating_customer_id.txt", SystemRatingStorage.customerId);
        FileStorage.saveToFile("rating_customer_name.txt", SystemRatingStorage.customerName);
        FileStorage.saveToFile("rating_value.txt", SystemRatingStorage.rating);
        FileStorage.saveToFile("rating_feedback.txt", SystemRatingStorage.feedback);
        FileStorage.saveToFile("rating_date.txt", SystemRatingStorage.ratingDate);
        
        FileStorage.saveToFile("redeemed_customer_id.txt", RedeemedGiftsStorage.customerId);
        FileStorage.saveToFile("redeemed_gift_id.txt", RedeemedGiftsStorage.giftId);
        FileStorage.saveToFile("redeemed_gift_name.txt", RedeemedGiftsStorage.giftName);
        FileStorage.saveToFile("redeemed_points.txt", RedeemedGiftsStorage.pointsUsed);
        FileStorage.saveToFile("redeemed_date.txt", RedeemedGiftsStorage.redemptionDate);
        FileStorage.saveToFile("redeemed_status.txt", RedeemedGiftsStorage.redemptionStatus);
        
        System.out.println("\n📁 All data saved successfully!");
        System.out.println("   - Customer files: data/customers/");
        System.out.println("   - Scheme files: data/schemes/");
        System.out.println("   - Payment files: data/payments/");
        System.out.println("   - Credit files: data/credit/");
        System.out.println("   - Offer files: data/offers/");
        System.out.println("   - Gift files: data/gifts/");
    }
}

/* ================= ADMIN MODULE ================= */
class AdminModule {
Scanner sc = new Scanner(System.in);
void adminMenu() {
int choice;
do {
System.out.println("\n====== ADMIN : SYSTEM MANAGEMENT ======");
System.out.println("1. Create New Gold Chit Scheme");
System.out.println("2. View All Schemes");
System.out.println("3. Update Existing Scheme");
System.out.println("4. Activate / Deactivate Scheme");
System.out.println("5. Set Making Charges for Gold");
System.out.println("6. Set Melting Loss Percentage");
System.out.println("7. Set Gold Rate Per Gram");
System.out.println("8. Create Special Offer/Discount");
System.out.println("9. View All Offers");
System.out.println("10. Update Offer Status");
System.out.println("11. Manage Gifts for Points Redemption");
System.out.println("0. Exit");
System.out.print("Enter Your Choice: ");
choice = sc.nextInt();
sc.nextLine();
switch (choice) {
case 1:
createScheme();
DataManager.saveAllData();
break;
case 2:
viewSchemes();
break;
case 3:
updateScheme();
DataManager.saveAllData();
break;
case 4:
activateScheme();
DataManager.saveAllData();
break;
case 5:
setMakingCharges();
DataManager.saveAllData();
break;
case 6:
setMeltingLoss();
DataManager.saveAllData();
break;
case 7:
setGoldRate();
DataManager.saveAllData();
break;
case 8:
createOffer();
DataManager.saveAllData();
break;
case 9:
viewOffers();
break;
case 10:
updateOfferStatus();
DataManager.saveAllData();
break;
case 11:
manageGifts();
DataManager.saveAllData();
break;
case 0:
System.out.println("Exiting Admin Menu...");
break;
default:
System.out.println("Invalid Choice");
}
} while (choice != 0);
}
/* CREATE NEW SCHEME */
void createScheme() {
System.out.println("\n--- Create New Gold Chit Scheme ---");
System.out.print("Enter Scheme ID: ");
String id = sc.nextLine();
System.out.print("Enter Scheme Name: ");
String name = sc.nextLine();
System.out.print("Enter Scheme Type (Fixed/Flexible): ");
String type = sc.nextLine();
System.out.print("Enter Duration (Months): ");
String duration = sc.nextLine();
System.out.print("Enter Start Date: ");
String date = sc.nextLine();
String monthly = "-";
String min = "-";
String max = "-";
if(type.equalsIgnoreCase("Fixed")){
System.out.print("Enter Monthly Amount: ");
monthly = sc.nextLine();
}else{
System.out.print("Enter Minimum Amount: ");
min = sc.nextLine();
System.out.print("Enter Maximum Amount: ");
max = sc.nextLine();
}
SchemeStorage.schemeId.add(id);
SchemeStorage.schemeName.add(name);
SchemeStorage.schemeType.add(type);
SchemeStorage.duration.add(duration);
SchemeStorage.date.add(date);
SchemeStorage.monthlyAmount.add(monthly);
SchemeStorage.minAmount.add(min);
SchemeStorage.maxAmount.add(max);
SchemeStorage.status.add("Active");
SchemeStorage.reason.add("-");
System.out.println("Scheme Created Successfully!");
}
/* VIEW ALL SCHEMES */
void viewSchemes(){
System.out.println("\n------ AVAILABLE SCHEMES ------");
if(SchemeStorage.schemeId.size()==0){
System.out.println("No Schemes Available");
return;
}
for(int i=0;i<SchemeStorage.schemeId.size();i++){
System.out.println(
"ID : " + SchemeStorage.schemeId.get(i) +
" | Name : " + SchemeStorage.schemeName.get(i) +
" | Type : " + SchemeStorage.schemeType.get(i) +
" | Duration : " + SchemeStorage.duration.get(i) +
" | Date : " + SchemeStorage.date.get(i) +
" | Monthly : " + SchemeStorage.monthlyAmount.get(i) +
" | Min : " + SchemeStorage.minAmount.get(i) +
" | Max : " + SchemeStorage.maxAmount.get(i)
);
}
}
/* UPDATE SCHEME */
void updateScheme(){
System.out.println("\n--- Update Scheme ---");
System.out.print("Enter Scheme ID: ");
String id = sc.nextLine();
boolean found = false;
for(int i=0;i<SchemeStorage.schemeId.size();i++){
if(SchemeStorage.schemeId.get(i).equals(id)){
System.out.print("Enter New Scheme Name: ");
SchemeStorage.schemeName.set(i, sc.nextLine());
System.out.print("Enter New Scheme Type (Fixed/Flexible): ");
String newType = sc.nextLine();
SchemeStorage.schemeType.set(i, newType);
System.out.print("Enter New Duration (Months): ");
SchemeStorage.duration.set(i, sc.nextLine());
if(newType.equalsIgnoreCase("Fixed")){
System.out.print("Enter New Monthly Amount: ");
String monthly = sc.nextLine();
SchemeStorage.monthlyAmount.set(i, monthly);
SchemeStorage.minAmount.set(i, "-");
SchemeStorage.maxAmount.set(i, "-");
} else if(newType.equalsIgnoreCase("Flexible")){
System.out.print("Enter New Minimum Amount: ");
String min = sc.nextLine();
SchemeStorage.minAmount.set(i, min);
System.out.print("Enter New Maximum Amount: ");
String max = sc.nextLine();
SchemeStorage.maxAmount.set(i, max);
SchemeStorage.monthlyAmount.set(i, "-");
}
System.out.print("Enter New Start Date: ");
SchemeStorage.date.set(i, sc.nextLine());
found = true;
System.out.println("Scheme Updated Successfully!");
}
}
if(!found){
System.out.println("Scheme Not Found");
}
}
/* ACTIVATE / DEACTIVATE */
void activateScheme(){
System.out.println("\n--- Activate / Deactivate Scheme ---");
System.out.print("Enter Scheme ID: ");
String id = sc.nextLine();
System.out.print("Enter Scheme Name: ");
String name = sc.nextLine();
System.out.print("Enter Scheme Type: ");
String type = sc.nextLine();
boolean found=false;
for(int i=0;i<SchemeStorage.schemeId.size();i++){
if(SchemeStorage.schemeId.get(i).equals(id) &&
SchemeStorage.schemeName.get(i).equalsIgnoreCase(name) &&
SchemeStorage.schemeType.get(i).equalsIgnoreCase(type)){
System.out.print("Enter New Status (Active/Inactive): ");
String newStatus = sc.nextLine();
System.out.print("Enter Reason: ");
String reason = sc.nextLine();
SchemeStorage.status.set(i, newStatus);
SchemeStorage.reason.set(i, reason);
found = true;
}
}
if(found==false){
System.out.println("Scheme Not Found");
}
}
/* SET MAKING CHARGES */
void setMakingCharges(){
System.out.println("\n--- Set Making Charges ---");
System.out.print("Enter Gold Type: ");
String goldType = sc.nextLine();
System.out.print("Enter Making Charge %: ");
double charge = sc.nextDouble();
sc.nextLine();
SchemeStorage.makingChargePercentage = charge;
System.out.print("Enter Effective Date: ");
String date = sc.nextLine();
System.out.println("Making Charges Updated Successfully!");
}
/* SET MELTING LOSS */
void setMeltingLoss(){
System.out.println("\n--- Set Melting Loss Percentage ---");
System.out.print("Enter Gold Type: ");
String goldType = sc.nextLine();
System.out.print("Enter Melting Loss %: ");
double loss = sc.nextDouble();
sc.nextLine();
SchemeStorage.meltingLossPercentage = loss;
System.out.print("Enter Effective Date: ");
String date = sc.nextLine();
System.out.println("Melting Loss Updated Successfully!");
}
/* SET GOLD RATE */
void setGoldRate(){
System.out.println("\n--- Set Gold Rate Per Gram ---");
System.out.print("Enter Gold Rate Per Gram: ");
double rate = sc.nextDouble();
sc.nextLine();
SchemeStorage.goldRatePerGram = rate;
System.out.print("Enter Effective Date: ");
String date = sc.nextLine();
System.out.println("Gold Rate Updated Successfully!");
}

/* OFFER MANAGEMENT */
void createOffer(){
System.out.println("\n--- Create Special Offer/Discount ---");
System.out.print("Enter Offer ID: ");
String id = sc.nextLine();
System.out.print("Enter Offer Name: ");
String name = sc.nextLine();
System.out.print("Enter Offer Type (making_charge/festival_bonus/discount): ");
String type = sc.nextLine();
System.out.print("Enter Discount Percentage: ");
String discount = sc.nextLine();
System.out.print("Enter Valid From Date (dd-MM-yyyy): ");
String from = sc.nextLine();
System.out.print("Enter Valid To Date (dd-MM-yyyy): ");
String to = sc.nextLine();
System.out.print("Enter Applicable Scheme IDs (comma separated, or 'ALL'): ");
String schemes = sc.nextLine();

OfferStorage.offerId.add(id);
OfferStorage.offerName.add(name);
OfferStorage.offerType.add(type);
OfferStorage.discountPercentage.add(discount);
OfferStorage.validFrom.add(from);
OfferStorage.validTo.add(to);
OfferStorage.applicableSchemes.add(schemes);
OfferStorage.offerStatus.add("Active");

System.out.println("✅ Offer Created Successfully!");
System.out.println("Customers can now avail this offer!");
}

void viewOffers(){
System.out.println("\n====== ALL SPECIAL OFFERS ======");
if(OfferStorage.offerId.size() == 0){
System.out.println("No Offers Available");
return;
}
System.out.println("----------------------------------------------------------------------------------------------------------");
System.out.printf("%-8s %-20s %-15s %-10s %-12s %-12s %-15s %-10s\n", 
"ID", "Name", "Type", "Discount", "Valid From", "Valid To", "Applicable", "Status");
System.out.println("----------------------------------------------------------------------------------------------------------");
for(int i=0; i<OfferStorage.offerId.size(); i++){
System.out.printf("%-8s %-20s %-15s %-10s %-12s %-12s %-15s %-10s\n",
OfferStorage.offerId.get(i),
OfferStorage.offerName.get(i).length()>18?OfferStorage.offerName.get(i).substring(0,15)+"...":OfferStorage.offerName.get(i),
OfferStorage.offerType.get(i),
OfferStorage.discountPercentage.get(i)+"%",
OfferStorage.validFrom.get(i),
OfferStorage.validTo.get(i),
OfferStorage.applicableSchemes.get(i).length()>13?OfferStorage.applicableSchemes.get(i).substring(0,10)+"...":OfferStorage.applicableSchemes.get(i),
OfferStorage.offerStatus.get(i));
}
System.out.println("----------------------------------------------------------------------------------------------------------");
}

void updateOfferStatus(){
System.out.println("\n--- Update Offer Status ---");
viewOffers();
System.out.print("Enter Offer ID to update: ");
String id = sc.nextLine();
boolean found = false;
for(int i=0; i<OfferStorage.offerId.size(); i++){
if(OfferStorage.offerId.get(i).equals(id)){
System.out.print("Enter New Status (Active/Inactive): ");
String newStatus = sc.nextLine();
OfferStorage.offerStatus.set(i, newStatus);
found = true;
System.out.println("Offer Status Updated Successfully!");
break;
}
}
if(!found){
System.out.println("Offer Not Found!");
}
}

/* ADMIN GIFT MANAGEMENT */
void manageGifts(){
int choice;
do{
System.out.println("\n====== GIFT MANAGEMENT ======");
System.out.println("1. View All Gifts");
System.out.println("2. Add New Gift");
System.out.println("3. Update Gift");
System.out.println("4. Remove Gift");
System.out.println("5. View Redemption History");
System.out.println("0. Back");
System.out.print("Enter Choice: ");
choice = sc.nextInt();
sc.nextLine();
switch(choice){
case 1:
viewAllGifts();
break;
case 2:
addNewGift();
DataManager.saveAllData();
break;
case 3:
updateGift();
DataManager.saveAllData();
break;
case 4:
removeGift();
DataManager.saveAllData();
break;
case 5:
viewRedemptionHistory();
break;
case 0:
System.out.println("Back to Main Menu...");
break;
default:
System.out.println("Invalid Choice!");
}
}while(choice != 0);
}

void viewAllGifts(){
System.out.println("\n====== AVAILABLE GIFTS ======");
if(GiftStorage.giftId.size() == 0){
System.out.println("No Gifts Available");
return;
}
System.out.println("--------------------------------------------------------------------------------------------------------------");
System.out.printf("%-10s %-25s %-12s %-15s %-30s %-10s\n", 
"Gift ID", "Gift Name", "Points", "Type", "Description", "Status");
System.out.println("--------------------------------------------------------------------------------------------------------------");
for(int i=0; i<GiftStorage.giftId.size(); i++){
System.out.printf("%-10s %-25s %-12s %-15s %-30s %-10s\n",
GiftStorage.giftId.get(i),
GiftStorage.giftName.get(i).length()>23?GiftStorage.giftName.get(i).substring(0,20)+"...":GiftStorage.giftName.get(i),
GiftStorage.pointsRequired.get(i),
GiftStorage.giftType.get(i),
GiftStorage.giftDescription.get(i).length()>28?GiftStorage.giftDescription.get(i).substring(0,25)+"...":GiftStorage.giftDescription.get(i),
GiftStorage.giftStatus.get(i));
}
System.out.println("--------------------------------------------------------------------------------------------------------------");
System.out.println("💡 Tip: Customers can redeem points for these gifts!");
}

void addNewGift(){
System.out.println("\n--- Add New Gift ---");
System.out.print("Enter Gift ID: ");
String id = sc.nextLine();
System.out.print("Enter Gift Name: ");
String name = sc.nextLine();
System.out.print("Enter Points Required: ");
String points = sc.nextLine();
System.out.print("Enter Gift Type (voucher/discount/physical/digital): ");
String type = sc.nextLine();
System.out.print("Enter Gift Description: ");
String desc = sc.nextLine();

GiftStorage.giftId.add(id);
GiftStorage.giftName.add(name);
GiftStorage.pointsRequired.add(points);
GiftStorage.giftType.add(type);
GiftStorage.giftDescription.add(desc);
GiftStorage.giftStatus.add("Active");

System.out.println("✅ Gift Added Successfully!");
}

void updateGift(){
viewAllGifts();
System.out.print("\nEnter Gift ID to update: ");
String id = sc.nextLine();
boolean found = false;
for(int i=0; i<GiftStorage.giftId.size(); i++){
if(GiftStorage.giftId.get(i).equals(id)){
System.out.print("Enter New Gift Name (" + GiftStorage.giftName.get(i) + "): ");
String newName = sc.nextLine();
if(!newName.isEmpty()) GiftStorage.giftName.set(i, newName);
System.out.print("Enter New Points Required (" + GiftStorage.pointsRequired.get(i) + "): ");
String newPoints = sc.nextLine();
if(!newPoints.isEmpty()) GiftStorage.pointsRequired.set(i, newPoints);
System.out.print("Enter New Gift Type (" + GiftStorage.giftType.get(i) + "): ");
String newType = sc.nextLine();
if(!newType.isEmpty()) GiftStorage.giftType.set(i, newType);
System.out.print("Enter New Description (" + GiftStorage.giftDescription.get(i) + "): ");
String newDesc = sc.nextLine();
if(!newDesc.isEmpty()) GiftStorage.giftDescription.set(i, newDesc);
System.out.print("Enter New Status (Active/Inactive): ");
String newStatus = sc.nextLine();
if(!newStatus.isEmpty()) GiftStorage.giftStatus.set(i, newStatus);
found = true;
System.out.println("✅ Gift Updated Successfully!");
break;
}
}
if(!found) System.out.println("Gift Not Found!");
}

void removeGift(){
viewAllGifts();
System.out.print("\nEnter Gift ID to remove: ");
String id = sc.nextLine();
boolean found = false;
for(int i=0; i<GiftStorage.giftId.size(); i++){
if(GiftStorage.giftId.get(i).equals(id)){
GiftStorage.giftId.remove(i);
GiftStorage.giftName.remove(i);
GiftStorage.pointsRequired.remove(i);
GiftStorage.giftType.remove(i);
GiftStorage.giftDescription.remove(i);
GiftStorage.giftStatus.remove(i);
found = true;
System.out.println("✅ Gift Removed Successfully!");
break;
}
}
if(!found) System.out.println("Gift Not Found!");
}

void viewRedemptionHistory(){
System.out.println("\n====== GIFT REDEMPTION HISTORY ======");
if(RedeemedGiftsStorage.customerId.size() == 0){
System.out.println("No redemptions yet!");
return;
}
System.out.println("----------------------------------------------------------------------------------------");
System.out.printf("%-12s %-15s %-20s %-10s %-15s %-10s\n",
"Customer ID", "Gift ID", "Gift Name", "Points", "Date", "Status");
System.out.println("----------------------------------------------------------------------------------------");
for(int i=0; i<RedeemedGiftsStorage.customerId.size(); i++){
System.out.printf("%-12s %-15s %-20s %-10s %-15s %-10s\n",
RedeemedGiftsStorage.customerId.get(i),
RedeemedGiftsStorage.giftId.get(i),
RedeemedGiftsStorage.giftName.get(i).length()>18?RedeemedGiftsStorage.giftName.get(i).substring(0,15)+"...":RedeemedGiftsStorage.giftName.get(i),
RedeemedGiftsStorage.pointsUsed.get(i),
RedeemedGiftsStorage.redemptionDate.get(i),
RedeemedGiftsStorage.redemptionStatus.get(i));
}
System.out.println("----------------------------------------------------------------------------------------");
}
}
/* ================= ACCOUNT OFFICER MODULE ================= */
class AccountOfficer {
Scanner sc = new Scanner(System.in);
ArrayList<Double> goldRate = new ArrayList<>();
ArrayList<String> goldDate = new ArrayList<>();
/* OFFICER MENU */
void officerMenu(){
int choice;
do {
System.out.println("\n====== ACCOUNT OFFICER MENU ======");
System.out.println("1. Verify Customer Payment");
System.out.println("2. Update Daily Gold Rate");
System.out.println("3. View Gold Rate History");
System.out.println("4. Send Payment Reminder Notification");
System.out.println("5. Calculate Late Payment Penalty");
System.out.println("6. Process Refund");
System.out.println("7. Generate Financial Report");
System.out.println("8. Set Customer Credit Score");
System.out.println("9. View Customer Credit Scores");
System.out.println("10. View All Payments with Details");  // NEW OPTION
System.out.println("0. Exit");
System.out.print("Enter Your Choice: ");
choice = sc.nextInt();
sc.nextLine();
switch (choice) {
case 1:
verifyPayment();
break;
case 2:
updateGoldRate();
DataManager.saveAllData();
break;
case 3:
viewGoldRateHistory();
break;
case 4:
sendReminder();
break;
case 5:
latePenalty();
break;
case 6:
processRefund();
break;
case 7:
financialReport();
break;
case 8:
setCreditScore();
DataManager.saveAllData();
break;
case 9:
viewCreditScores();
break;
case 10:
viewAllPaymentsWithDetails();  // NEW FUNCTION CALL
break;
case 0:
System.out.println("Exiting Account Officer Menu...");
break;
default:
System.out.println("Invalid Choice");
}
} while (choice != 0);
}

/* NEW: VIEW ALL PAYMENTS WITH FULL DETAILS */
void viewAllPaymentsWithDetails(){
System.out.println("\n╔══════════════════════════════════════════════════════════════════════════════════════════════════════════════════════════════════════╗");
System.out.println("║                                                         ALL PAYMENTS DETAILS                                                         ║");
System.out.println("╠══════════════════════════════════════════════════════════════════════════════════════════════════════════════════════════════════════╣");
System.out.printf("║ %-4s │ %-12s │ %-25s │ %-10s │ %-12s │ %-15s │ %-12s ║\n", "No", "Customer ID", "Customer Name", "Scheme ID", "Amount (₹)", "Payment Date", "Method");
System.out.println("╠══════════════════════════════════════════════════════════════════════════════════════════════════════════════════════════════════════╣");

if(PaymentStorage.customerId.isEmpty()){
System.out.println("║                                    NO PAYMENT RECORDS FOUND!                                                                         ║");
} else {
double totalAmount = 0;
for(int i = 0; i < PaymentStorage.customerId.size(); i++){
String shortName = PaymentStorage.customerName.get(i).length() > 25 ? 
PaymentStorage.customerName.get(i).substring(0, 22) + "..." : 
PaymentStorage.customerName.get(i);
System.out.printf("║ %-4d │ %-12s │ %-25s │ %-10s │ %-12s │ %-15s │ %-12s ║\n",
(i+1),
PaymentStorage.customerId.get(i),
shortName,
PaymentStorage.schemeId.get(i),
"₹" + String.format("%.2f", Double.parseDouble(PaymentStorage.paymentAmount.get(i))),
PaymentStorage.paymentDate.get(i),
PaymentStorage.paymentMethod.get(i));
totalAmount += Double.parseDouble(PaymentStorage.paymentAmount.get(i));
}
System.out.println("╠══════════════════════════════════════════════════════════════════════════════════════════════════════════════════════════════════════╣");
System.out.printf("║ %-94s Total Amount: ₹%-10.2f %38s ║\n", "", totalAmount, "");
}
System.out.println("╚══════════════════════════════════════════════════════════════════════════════════════════════════════════════════════════════════════╝\n");
}

/* VERIFY CUSTOMER PAYMENT - SHOWS ALL PENDING PAYMENTS DIRECTLY */
 /* VERIFY CUSTOMER PAYMENT - SHOWS PAID & PENDING CUSTOMERS */
void verifyPayment(){
    System.out.println("\n╔══════════════════════════════════════════════════════════════════════════════════════════════════════════════╗");
    System.out.println("║                         CUSTOMER PAYMENT VERIFICATION REPORT                                                ║");
    System.out.println("╚══════════════════════════════════════════════════════════════════════════════════════════════════════════════╝");
    
    // ==================== PART 1: CUSTOMERS WHO HAVE PAID ====================
    System.out.println("\n╔══════════════════════════════════════════════════════════════════════════════════════════════════════════════╗");
    System.out.println("║                          ✅ CUSTOMERS WHO HAVE PAID (Payment History) ✅                                      ║");
    System.out.println("╠══════════════════════════════════════════════════════════════════════════════════════════════════════════════╣");
    System.out.printf("║ %-4s │ %-12s │ %-25s │ %-15s │ %-15s ║\n", "No", "Customer ID", "Customer Name", "Payment ID", "Payment Date");
    System.out.println("╠══════════════════════════════════════════════════════════════════════════════════════════════════════════════╣");
    
    if(PaymentStorage.customerId.isEmpty()){
        System.out.println("║                                      NO PAYMENTS FOUND YET!                                                 ║");
    } else {
        for(int i = 0; i < PaymentStorage.customerId.size(); i++){
            String paymentId = "PAY" + String.format("%04d", (i+1));
            String shortName = PaymentStorage.customerName.get(i).length() > 25 ? 
                PaymentStorage.customerName.get(i).substring(0, 22) + "..." : 
                PaymentStorage.customerName.get(i);
            System.out.printf("║ %-4d │ %-12s │ %-25s │ %-15s │ %-15s ║\n",
                (i+1),
                PaymentStorage.customerId.get(i),
                shortName,
                paymentId,
                PaymentStorage.paymentDate.get(i));
        }
    }
    System.out.println("╚══════════════════════════════════════════════════════════════════════════════════════════════════════════════╝");
    
    // ==================== PART 2: CUSTOMERS WHO HAVE NOT PAID ====================
    System.out.println("\n╔══════════════════════════════════════════════════════════════════════════════════════════════════════════════╗");
    System.out.println("║                          ❌ CUSTOMERS WHO HAVE NOT PAID (Pending) ❌                                          ║");
    System.out.println("╠══════════════════════════════════════════════════════════════════════════════════════════════════════════════╣");
    System.out.printf("║ %-4s │ %-12s │ %-25s │ %-15s ║\n", "No", "Customer ID", "Customer Name", "Status");
    System.out.println("╠══════════════════════════════════════════════════════════════════════════════════════════════════════════════╣");
    
    // Get current month
    LocalDate today = LocalDate.now();
    String currentMonth = String.format("%02d-%04d", today.getMonthValue(), today.getYear());
    
    // Find customers who registered but haven't paid this month
    ArrayList<String> pendingCustomers = new ArrayList<>();
    ArrayList<String> pendingNames = new ArrayList<>();
    
    for(int i = 0; i < CustomerAccountStorage.customerId.size(); i++){
        String custId = CustomerAccountStorage.customerId.get(i);
        String custName = CustomerAccountStorage.name.get(i);
        
        // Check if this customer has paid this month
        boolean paidThisMonth = false;
        for(int j = 0; j < PaymentStorage.customerId.size(); j++){
            if(PaymentStorage.customerId.get(j).equals(custId)){
                String paymentDateStr = PaymentStorage.paymentDate.get(j);
                try {
                    LocalDate paymentDate = LocalDate.parse(paymentDateStr, DateTimeFormatter.ofPattern("dd-MM-yyyy"));
                    String paymentMonth = String.format("%02d-%04d", paymentDate.getMonthValue(), paymentDate.getYear());
                    if(paymentMonth.equals(currentMonth)){
                        paidThisMonth = true;
                        break;
                    }
                } catch(Exception e) {}
            }
        }
        
        if(!paidThisMonth){
            pendingCustomers.add(custId);
            pendingNames.add(custName);
        }
    }
    
    if(pendingCustomers.isEmpty()){
        System.out.println("║                                      ALL CUSTOMERS HAVE PAID THIS MONTH! ✅                                         ║");
    } else {
        for(int i = 0; i < pendingCustomers.size(); i++){
            String shortName = pendingNames.get(i).length() > 25 ? 
                pendingNames.get(i).substring(0, 22) + "..." : 
                pendingNames.get(i);
            System.out.printf("║ %-4d │ %-12s │ %-25s │ %-15s ║\n",
                (i+1),
                pendingCustomers.get(i),
                shortName,
                "PENDING");
        }
    }
    System.out.println("╚══════════════════════════════════════════════════════════════════════════════════════════════════════════════╝\n");
}

/* UPDATE DAILY GOLD RATE */
void updateGoldRate(){
System.out.println("\n--- Update Daily Gold Rate ---");
System.out.print("Enter Gold Type (22K/24K) : ");
sc.nextLine();
String type = sc.nextLine();
System.out.print("Enter New Gold Rate : ");
double rate = sc.nextDouble();
sc.nextLine();
System.out.print("Enter Date : ");
String date = sc.nextLine();
goldRate.add(rate);
goldDate.add(date);
System.out.println("Gold Rate Updated Successfully!");
}
/* VIEW GOLD RATE HISTORY */
void viewGoldRateHistory(){
System.out.println("\n===== GOLD RATE HISTORY =====");
if(goldRate.size() == 0){
System.out.println("No Gold Rate Records Available.");
return;
}
for(int i = 0; i < goldRate.size(); i++){
System.out.println("Record " + (i + 1));
System.out.println("Date      : " + goldDate.get(i));
System.out.println("Gold Rate : " + goldRate.get(i));
System.out.println("-----------------------------");
}
}
/* SEND PAYMENT REMINDER - AUTOMATIC, NO ENTER REQUIRED */
void sendReminder(){
System.out.println("\n--- Payment Reminder Notification ---");
java.time.LocalDate today = java.time.LocalDate.now();
boolean reminderSent = false;
for(int i = 0; i < PaymentStorage.customerId.size(); i++){
try{
java.time.LocalDate paymentDate =
java.time.LocalDate.parse(PaymentStorage.paymentDate.get(i),
java.time.format.DateTimeFormatter.ofPattern("dd-MM-yyyy"));
java.time.LocalDate dueDate = paymentDate.plusDays(30);
java.time.LocalDate reminderDate = dueDate.minusDays(3);
if(today.equals(reminderDate)){
System.out.println("\n📢 REMINDER SENT TO CUSTOMER");
System.out.println("Customer ID   : " + PaymentStorage.customerId.get(i));
System.out.println("Customer Name : " + PaymentStorage.customerName.get(i));
System.out.println("Scheme ID     : " + PaymentStorage.schemeId.get(i));
System.out.println("Due Date      : " + dueDate.format(java.time.format.DateTimeFormatter.ofPattern("dd-MM-yyyy")));
System.out.println("Message : Your installment is due in 3 days. Please pay on time.");
System.out.println("--------------------------------------");
reminderSent = true;
}
}catch(Exception e){
// Skip invalid dates
}
}
if(!reminderSent){
System.out.println("No payment reminders needed for today.");
System.out.println("All customers have paid on time or reminders not due.");
}
}
/* CALCULATE LATE PAYMENT PENALTY */
void latePenalty() {
System.out.println("\n--- Calculate Late Payment Penalty ---");
System.out.print("Customer ID: ");
String cid = sc.next();
System.out.print("Installment Amount: ");
double amount = sc.nextDouble();
System.out.print("Late Days: ");
int days = sc.nextInt();
System.out.print("Penalty Rate per Day: ");
double rate = sc.nextDouble();
double penalty = days * rate;
sc.nextLine();
System.out.print("Officer Name: ");
String officer = sc.nextLine();
System.out.print("Date: ");
String date = sc.nextLine();
System.out.print("Remarks: ");
String remarks = sc.nextLine();
System.out.println("Total Penalty = " + penalty);
}
/* PROCESS REFUND - UPDATED TO ACCEPT ALPHANUMERIC CUSTOMER ID */
void processRefund() {
System.out.println("\n--- Process Refund ---");
System.out.print("Customer ID (Alphanumeric, e.g., CUST1001): ");
String cid = sc.nextLine();
System.out.print("Total Paid Amount: ");
double paid = sc.nextDouble();
System.out.print("Deduction Amount: ");
double deduct = sc.nextDouble();
double refund = paid - deduct;
sc.nextLine();
System.out.print("Refund Date: ");
String date = sc.nextLine();
System.out.print("Refund Method: ");
String method = sc.nextLine();
System.out.print("Officer Name: ");
String officer = sc.nextLine();
System.out.print("Remarks: ");
String remarks = sc.nextLine();
System.out.println("Refund Amount = " + refund);
System.out.println("✅ Refund Processed Successfully for Customer ID: " + cid);
}
/* GENERATE FINANCIAL REPORT */
void financialReport() {
System.out.println("\n--- Generate Financial Report ---");
if(PaymentStorage.paymentAmount.size() == 0){
System.out.println("No Payment Data Available. Cannot Generate Report.");
return;
}
double totalCollection = 0;
for(int i = 0; i < PaymentStorage.paymentAmount.size(); i++){
try {
totalCollection += Double.parseDouble(PaymentStorage.paymentAmount.get(i));
} catch(NumberFormatException e) {
System.out.println("Invalid payment amount format for record " + i);
}
}
double totalRefund = 0;
double profit = totalCollection - totalRefund;
System.out.print("Report ID: ");
int rid = sc.nextInt();
sc.nextLine();
System.out.print("Report Type: ");
String type = sc.nextLine();
System.out.print("Report Date: ");
String date = sc.nextLine();
System.out.print("Generated By: ");
String officer = sc.nextLine();
System.out.print("Remarks: ");
String remarks = sc.nextLine();
System.out.println("\n========= FINANCIAL REPORT =========");
System.out.println("Report ID        : " + rid);
System.out.println("Report Type      : " + type);
System.out.println("Report Date      : " + date);
System.out.println("------------------------------------");
System.out.println("Total Collection : " + totalCollection);
System.out.println("Total Refund     : " + totalRefund);
System.out.println("Net Profit       : " + profit);
System.out.println("------------------------------------");
System.out.println("Generated By     : " + officer);
System.out.println("Remarks          : " + remarks);
System.out.println("====================================");
}

/* SET CREDIT SCORE MANUALLY WITH ENHANCED POINTS */
void setCreditScore(){
System.out.println("\n--- Set Customer Credit Score ---");
System.out.print("Enter Customer ID: ");
String cid = sc.nextLine();
System.out.print("Enter Customer Name: ");
String cname = sc.nextLine();

int totalPayments = 0;
int latePayments = 0;
int creditPointsEarned = 0;

for(int i=0; i<PaymentStorage.customerId.size(); i++){
if(PaymentStorage.customerId.get(i).equals(cid) && 
PaymentStorage.customerName.get(i).equalsIgnoreCase(cname)){
totalPayments++;
try{
LocalDate paymentDate = LocalDate.parse(PaymentStorage.paymentDate.get(i), 
DateTimeFormatter.ofPattern("dd-MM-yyyy"));
int dayOfMonth = paymentDate.getDayOfMonth();
if(dayOfMonth <= 5){
creditPointsEarned += 50;
System.out.println("🏆 EXCELLENT! Payment before 5th! +50 credit points");
} else if(dayOfMonth <= 10){
creditPointsEarned += 25;
System.out.println("🌟 VERY GOOD! Payment on 1st-10th! +25 credit points");
} else if(dayOfMonth <= 15){
creditPointsEarned += 10;
System.out.println("✅ Good! Payment by 15th! +10 credit points");
} else if(dayOfMonth <= 20){
creditPointsEarned += 5;
System.out.println("⚠️ Payment between 16th-20th! +5 credit points");
latePayments++;
} else if(dayOfMonth <= 25){
creditPointsEarned += 0;
System.out.println("⚠️ Late payment (21st-25th)! No points added");
latePayments++;
} else {
creditPointsEarned -= 10;
System.out.println("❌ VERY LATE payment! -10 credit points penalty");
latePayments++;
}
}catch(Exception e){
}
}
}

int score = 700;
String ratingStars = "";

if(totalPayments > 0){
double onTimePercentage = ((totalPayments - latePayments) * 100.0) / totalPayments;
if(onTimePercentage >= 95){
score = 900;
ratingStars = "⭐⭐⭐⭐⭐";
} else if(onTimePercentage >= 85){
score = 800;
ratingStars = "⭐⭐⭐⭐";
} else if(onTimePercentage >= 70){
score = 700;
ratingStars = "⭐⭐⭐";
} else if(onTimePercentage >= 50){
score = 600;
ratingStars = "⭐⭐";
} else {
score = 500;
ratingStars = "⭐";
}
} else {
ratingStars = "⭐";
}

int redeemedPoints = 0;
for(int i=0; i<CreditScoreStorage.customerId.size(); i++){
if(CreditScoreStorage.customerId.get(i).equals(cid)){
if(CreditScoreStorage.redeemedPoints.size() > i){
try{
redeemedPoints = Integer.parseInt(CreditScoreStorage.redeemedPoints.get(i));
} catch(NumberFormatException e){}
}
break;
}
}

int totalPoints = creditPointsEarned - redeemedPoints;
if(totalPoints < 0) totalPoints = 0;

System.out.println("\nCalculated Credit Score: " + score);
System.out.println("Credit Points Earned: " + creditPointsEarned);
System.out.println("Redeemed Points: " + redeemedPoints);
System.out.println("Available Credit Points: " + totalPoints);
System.out.print("Do you want to modify this score? (yes/no): ");
String modify = sc.nextLine();
if(modify.equalsIgnoreCase("yes")){
try {
System.out.print("Enter Custom Credit Score (300-900): ");
score = sc.nextInt();
sc.nextLine();
System.out.print("Enter Credit Points: ");
totalPoints = sc.nextInt();
sc.nextLine();
if(score >= 800) ratingStars = "⭐⭐⭐⭐⭐";
else if(score >= 700) ratingStars = "⭐⭐⭐⭐";
else if(score >= 600) ratingStars = "⭐⭐⭐";
else if(score >= 500) ratingStars = "⭐⭐";
else ratingStars = "⭐";
} catch(InputMismatchException e) {
System.out.println("Invalid input! Keeping calculated values.");
sc.nextLine();
}
}

boolean found = false;
for(int i=0; i<CreditScoreStorage.customerId.size(); i++){
if(CreditScoreStorage.customerId.get(i).equals(cid)){
CreditScoreStorage.creditScore.set(i, String.valueOf(score));
CreditScoreStorage.rating.set(i, ratingStars);
CreditScoreStorage.totalPayments.set(i, String.valueOf(totalPayments));
CreditScoreStorage.latePayments.set(i, String.valueOf(latePayments));
if(CreditScoreStorage.creditPoints.size() > i){
CreditScoreStorage.creditPoints.set(i, String.valueOf(totalPoints));
} else {
CreditScoreStorage.creditPoints.add(String.valueOf(totalPoints));
}
found = true;
break;
}
}
if(!found){
CreditScoreStorage.customerId.add(cid);
CreditScoreStorage.customerName.add(cname);
CreditScoreStorage.creditScore.add(String.valueOf(score));
CreditScoreStorage.paymentHistory.add(totalPayments + "/" + latePayments);
CreditScoreStorage.rating.add(ratingStars);
CreditScoreStorage.totalPayments.add(String.valueOf(totalPayments));
CreditScoreStorage.latePayments.add(String.valueOf(latePayments));
CreditScoreStorage.creditPoints.add(String.valueOf(totalPoints));
CreditScoreStorage.redeemedPoints.add("0");
}
System.out.println("\n📊 Credit Score Set Successfully!");
System.out.println("Customer: " + cname);
System.out.println("Credit Score: " + score);
System.out.println("Available Credit Points: " + totalPoints);
System.out.println("Rating: " + ratingStars);
System.out.println("On-Time Payments: " + (totalPayments - latePayments) + "/" + totalPayments);
System.out.println("💡 Tip: Customers can redeem points for gifts in Customer Menu!");
}

/* VIEW CREDIT SCORES */
void viewCreditScores(){
System.out.println("\n====== CUSTOMER CREDIT SCORES ======");
if(CreditScoreStorage.customerId.size() == 0){
System.out.println("No Credit Score Records Available");
return;
}
System.out.println("------------------------------------------------------------------------------------------------------------------");
System.out.printf("%-10s %-20s %-10s %-12s %-10s %-10s %-10s %-10s\n", 
"CustomerID", "Name", "Score", "Points", "Redeemed", "Rating", "Total", "Late");
System.out.println("------------------------------------------------------------------------------------------------------------------");
for(int i=0; i<CreditScoreStorage.customerId.size(); i++){
String points = (CreditScoreStorage.creditPoints.size() > i) ? CreditScoreStorage.creditPoints.get(i) : "0";
String redeemed = (CreditScoreStorage.redeemedPoints.size() > i) ? CreditScoreStorage.redeemedPoints.get(i) : "0";
System.out.printf("%-10s %-20s %-10s %-12s %-10s %-10s %-10s %-10s\n",
CreditScoreStorage.customerId.get(i),
CreditScoreStorage.customerName.get(i).length()>18?CreditScoreStorage.customerName.get(i).substring(0,15)+"...":CreditScoreStorage.customerName.get(i),
CreditScoreStorage.creditScore.get(i),
points,
redeemed,
CreditScoreStorage.rating.get(i),
CreditScoreStorage.totalPayments.get(i),
CreditScoreStorage.latePayments.get(i));
}
System.out.println("------------------------------------------------------------------------------------------------------------------");
System.out.println("Rating: ⭐ = Poor, ⭐⭐⭐ = Average, ⭐⭐⭐⭐⭐ = Excellent");
System.out.println("Credit Points can be redeemed for gifts in Customer Menu!");
}
}
/* ================= CUSTOMER MODULE ================= */
class CustomerModule {
Scanner sc = new Scanner(System.in);
ArrayList<String[]> paymentHistory = new ArrayList<>();
ArrayList<String[]> joinedSchemes = new ArrayList<>();
String loggedInCustomerName = "";
String loggedInCustomerId = "";
void customerAccess(){
int choice;
do{
System.out.println("\n------ CUSTOMER ACCESS ------");
System.out.println("1. Register");
System.out.println("2. Login");
System.out.println("0. Exit");
System.out.print("Enter Choice : ");
choice = sc.nextInt();
switch(choice){
case 1:
registerCustomer();
DataManager.saveAllData();
break;
case 2:
if(loginCustomer()){
customerMenu();
}
break;
case 0:
System.out.println("Exit Customer Access");
break;
default:
System.out.println("Invalid Choice");
}
}while(choice!=0);
}
void registerCustomer(){
sc.nextLine();
System.out.println("\n------ CUSTOMER REGISTRATION ------");
System.out.print("Customer Name : ");
String name = sc.nextLine();
System.out.print("Phone Number : ");
String phone = sc.nextLine();
System.out.print("Email : ");
String email = sc.nextLine();
System.out.print("Address : ");
String address = sc.nextLine();
System.out.print("Create Username : ");
String user = sc.nextLine();
System.out.print("Create Password : ");
String pass = sc.nextLine();
System.out.print("Age : ");
String age = sc.nextLine();
System.out.print("Monthly Income (₹) : ");
String income = sc.nextLine();
CustomerAccountStorage.name.add(name);
CustomerAccountStorage.phone.add(phone);
CustomerAccountStorage.email.add(email);
CustomerAccountStorage.address.add(address);
CustomerAccountStorage.username.add(user);
CustomerAccountStorage.password.add(pass);
CustomerAccountStorage.age.add(age);
CustomerAccountStorage.monthlyIncome.add(income);
String customerId = "CUST" + (CustomerAccountStorage.customerId.size() + 1001);
CustomerAccountStorage.customerId.add(customerId);
System.out.println("✅ Registration Successful!");
System.out.println("Your Customer ID: " + customerId);
System.out.println("Please note your Customer ID for future login!");
}
boolean loginCustomer(){
sc.nextLine();
System.out.println("\n------ CUSTOMER LOGIN ------");
System.out.print("Enter Username : ");
String user = sc.nextLine();
System.out.print("Enter Password : ");
String pass = sc.nextLine();
for(int i=0;i<CustomerAccountStorage.username.size();i++){
if(CustomerAccountStorage.username.get(i).equals(user) &&
CustomerAccountStorage.password.get(i).equals(pass)){
System.out.println("✅ Login Successful!");
System.out.println("Welcome " + CustomerAccountStorage.name.get(i));
loggedInCustomerName = CustomerAccountStorage.name.get(i);
loggedInCustomerId = CustomerAccountStorage.customerId.get(i);
return true;
}
}
System.out.println("Invalid Username or Password");
return false;
}
void customerMenu(){
int choice;
do{
System.out.println("\n--------- CUSTOMER MENU ---------");
System.out.println("1. View Available Gold Schemes");
System.out.println("2. Join Gold Chit Scheme");
System.out.println("3. Make Monthly Payment");
System.out.println("4. View Payment History");
System.out.println("5. Check Chit Status and Maturity");
System.out.println("6. Purchase Gold After Maturity");
System.out.println("7. Download Invoice and Receipt");
System.out.println("8. Get Scheme Recommendation");
System.out.println("9. View Special Offers");
System.out.println("10. Redeem Credit Points for Gifts");
System.out.println("11. Chatbot Assistant");
System.out.println("0. Exit");
System.out.print("Enter Choice : ");
choice = sc.nextInt();
sc.nextLine();
switch(choice){
case 1: viewSchemes(); break;
case 2: joinScheme(); DataManager.saveAllData(); break;
case 3: makePayment(); DataManager.saveAllData(); break;
case 4: viewPaymentHistory(); break;
case 5: checkStatus(); break;
case 6: purchaseGold(); DataManager.saveAllData(); break;
case 7: downloadInvoice(); break;
case 8: getSchemeRecommendation(); break;
case 9: viewAndApplySpecialOffers(); break;
case 10: redeemCreditPointsForGifts(); DataManager.saveAllData(); break;
case 11: chatbotAssistant(); break;
}
}while(choice!=0);
}
/* VIEW SCHEMES CREATED BY ADMIN - FULL TABLE VIEW */
void viewSchemes(){
System.out.println("\n------ AVAILABLE GOLD SCHEMES ------");
if(SchemeStorage.schemeId.size()==0){
System.out.println("No Schemes Available");
return;
}
System.out.println("-------------------------------------------------------------------------------------------------------------------------------------");
System.out.printf("%-8s %-20s %-12s %-10s %-12s %-12s %-12s %-12s %-10s\n",
"ID", "NAME", "TYPE", "DURATION", "MONTHLY", "MIN AMOUNT", "MAX AMOUNT", "START DATE", "STATUS");
System.out.println("-------------------------------------------------------------------------------------------------------------------------------------");
for(int i=0;i<SchemeStorage.schemeId.size();i++){
String monthlyDisplay = SchemeStorage.monthlyAmount.get(i).equals("-") ? "N/A" : "₹" + SchemeStorage.monthlyAmount.get(i);
String minDisplay = SchemeStorage.minAmount.get(i).equals("-") ? "N/A" : "₹" + SchemeStorage.minAmount.get(i);
String maxDisplay = SchemeStorage.maxAmount.get(i).equals("-") ? "N/A" : "₹" + SchemeStorage.maxAmount.get(i);
System.out.printf("%-8s %-20s %-12s %-10s %-12s %-12s %-12s %-12s %-10s\n",
SchemeStorage.schemeId.get(i),
SchemeStorage.schemeName.get(i).length()>18?SchemeStorage.schemeName.get(i).substring(0,15)+"...":SchemeStorage.schemeName.get(i),
SchemeStorage.schemeType.get(i),
SchemeStorage.duration.get(i) + "m",
monthlyDisplay,
minDisplay,
maxDisplay,
SchemeStorage.date.get(i),
SchemeStorage.status.get(i));
}
System.out.println("-------------------------------------------------------------------------------------------------------------------------------------");
}
/* JOIN SCHEME - MODIFIED TO INCLUDE DATE */
void joinScheme(){
System.out.println("\n------ JOIN GOLD CHIT ------");
System.out.print("Customer Name : ");
String cname = sc.nextLine();
System.out.print("Customer ID : ");
String cid = sc.nextLine();
System.out.print("Scheme ID : ");
String sid = sc.nextLine();
System.out.print("Scheme Name : ");
String sname = sc.nextLine();
System.out.print("Scheme Type : ");
String stype = sc.nextLine();
System.out.print("Join Date (dd-MM-yyyy) : ");
String joinDate = sc.nextLine();
boolean validScheme = false;
int duration = 0;
for(int i = 0; i < SchemeStorage.schemeId.size(); i++){
if(SchemeStorage.schemeId.get(i).equals(sid) &&
SchemeStorage.schemeName.get(i).equalsIgnoreCase(sname) &&
SchemeStorage.schemeType.get(i).equalsIgnoreCase(stype)){
validScheme = true;
try {
duration = Integer.parseInt(SchemeStorage.duration.get(i));
} catch(NumberFormatException e) {
System.out.println("Invalid duration format for scheme!");
return;
}
break;
}
}
if(!validScheme){
System.out.println("Invalid Scheme Details!");
return;
}
String record[] = {cid, cname, sid, sname, stype, joinDate};
joinedSchemes.add(record);

SchemeCompletionStorage.customerId.add(cid);
SchemeCompletionStorage.schemeId.add(sid);
SchemeCompletionStorage.totalInstallments.add(String.valueOf(duration));
SchemeCompletionStorage.paidInstallments.add("0");
SchemeCompletionStorage.completionStatus.add("Active");
SchemeCompletionStorage.completionDate.add("-");
SchemeCompletionStorage.notified.add("No");

System.out.println("✅ Scheme Joined Successfully on " + joinDate + "!");
System.out.println("Total installments: " + duration);
System.out.println("Your scheme will auto-complete after " + duration + " payments!");
}
/* UNIFIED PAYMENT METHOD - UPDATED WITH CREDIT POINTS */
void makePayment(){
System.out.println("\n------ MAKE MONTHLY PAYMENT ------");
System.out.print("Customer ID : ");
String id = sc.nextLine();
System.out.print("Customer Name : ");
String name = sc.nextLine();
System.out.print("Scheme ID : ");
String scheme = sc.nextLine();

String schemeType = "";
double schemeAmount = 0;
boolean isFlexible = false;
double minAmount = 0, maxAmount = 0;

for(int i=0; i<SchemeStorage.schemeId.size(); i++){
if(SchemeStorage.schemeId.get(i).equals(scheme)){
schemeType = SchemeStorage.schemeType.get(i);
if(schemeType.equalsIgnoreCase("Fixed")){
try {
schemeAmount = Double.parseDouble(SchemeStorage.monthlyAmount.get(i));
System.out.println("Fixed Scheme - Monthly Amount: ₹" + schemeAmount);
} catch(NumberFormatException e) {
System.out.println("Invalid amount format for fixed scheme!");
return;
}
} else {
isFlexible = true;
try {
minAmount = Double.parseDouble(SchemeStorage.minAmount.get(i));
maxAmount = Double.parseDouble(SchemeStorage.maxAmount.get(i));
System.out.println("Flexible Scheme - Min Amount: ₹" + minAmount + ", Max Amount: ₹" + maxAmount);
} catch(NumberFormatException e) {
System.out.println("Invalid amount format for flexible scheme!");
return;
}
}
break;
}
}

double amount = 0;
if(!isFlexible){
amount = schemeAmount;
System.out.println("Amount to pay: ₹" + amount);
} else {
System.out.print("Enter Payment Amount (₹" + minAmount + " - ₹" + maxAmount + "): ");
try {
amount = sc.nextDouble();
if(amount < minAmount || amount > maxAmount){
System.out.println("Amount must be between ₹" + minAmount + " and ₹" + maxAmount);
return;
}
} catch(InputMismatchException e) {
System.out.println("Invalid amount format!");
sc.nextLine();
return;
}
sc.nextLine();
}

double actualAmount = amount;
double discount = checkApplicableOffers(scheme, actualAmount);
if(discount > 0){
actualAmount = actualAmount - (actualAmount * discount / 100);
System.out.println("🎉 Special Offer Applied! Discount: " + discount + "%");
System.out.println("Amount after discount: ₹" + actualAmount);
}

System.out.print("Payment Method (Cash/Card/UPI) : ");
String method = sc.nextLine();
System.out.print("Payment Date (dd-MM-yyyy) : ");
String date = sc.nextLine();

PaymentStorage.customerId.add(id);
PaymentStorage.customerName.add(name);
PaymentStorage.schemeId.add(scheme);
PaymentStorage.paymentAmount.add(String.valueOf(actualAmount));
PaymentStorage.paymentMethod.add(method);
PaymentStorage.paymentDate.add(date);

String record[] = {id, scheme, String.valueOf(actualAmount), date, method};
paymentHistory.add(record);

int dayOfMonth = 0;
int pointsEarned = 0;
try {
LocalDate paymentDate = LocalDate.parse(date, DateTimeFormatter.ofPattern("dd-MM-yyyy"));
dayOfMonth = paymentDate.getDayOfMonth();
if(dayOfMonth <= 5){
pointsEarned = 50;
System.out.println("🏆 EXCELLENT! Payment before 5th! +50 Credit Points!");
} else if(dayOfMonth <= 10){
pointsEarned = 25;
System.out.println("🌟 VERY GOOD! Payment on 1st-10th! +25 Credit Points!");
} else if(dayOfMonth <= 15){
pointsEarned = 10;
System.out.println("✅ Good! Payment by 15th! +10 Credit Points!");
} else if(dayOfMonth <= 20){
pointsEarned = 5;
System.out.println("⚠️ Payment between 16th-20th! +5 Credit Points!");
} else if(dayOfMonth <= 25){
pointsEarned = 0;
System.out.println("⚠️ Late payment (21st-25th)! No points added!");
} else {
pointsEarned = -10;
System.out.println("❌ VERY LATE payment (26th-31st)! -10 Credit Points Penalty!");
}
} catch(Exception e){}

// Update credit score
boolean found = false;
for(int i=0; i<CreditScoreStorage.customerId.size(); i++){
if(CreditScoreStorage.customerId.get(i).equals(id)){
int currentPoints = 0;
try {
currentPoints = Integer.parseInt(CreditScoreStorage.creditPoints.get(i));
} catch(NumberFormatException e){}
int newPoints = currentPoints + pointsEarned;
if(newPoints < 0) newPoints = 0;
CreditScoreStorage.creditPoints.set(i, String.valueOf(newPoints));

int total = 0;
int late = 0;
try {
total = Integer.parseInt(CreditScoreStorage.totalPayments.get(i)) + 1;
late = Integer.parseInt(CreditScoreStorage.latePayments.get(i));
if(dayOfMonth > 20) late++;
CreditScoreStorage.totalPayments.set(i, String.valueOf(total));
CreditScoreStorage.latePayments.set(i, String.valueOf(late));
} catch(NumberFormatException e){}

double onTimePercentage = ((total - late) * 100.0) / total;
int newScore = 700;
String rating = "⭐⭐⭐";
if(onTimePercentage >= 95){
newScore = 900;
rating = "⭐⭐⭐⭐⭐";
} else if(onTimePercentage >= 85){
newScore = 800;
rating = "⭐⭐⭐⭐";
} else if(onTimePercentage >= 70){
newScore = 700;
rating = "⭐⭐⭐";
} else if(onTimePercentage >= 50){
newScore = 600;
rating = "⭐⭐";
} else {
newScore = 500;
rating = "⭐";
}
CreditScoreStorage.creditScore.set(i, String.valueOf(newScore));
CreditScoreStorage.rating.set(i, rating);
found = true;
break;
}
}

if(!found){
CreditScoreStorage.customerId.add(id);
CreditScoreStorage.customerName.add(name);
CreditScoreStorage.creditScore.add("700");
CreditScoreStorage.paymentHistory.add("1/0");
CreditScoreStorage.rating.add("⭐⭐⭐");
CreditScoreStorage.totalPayments.add("1");
CreditScoreStorage.latePayments.add(dayOfMonth > 20 ? "1" : "0");
int points = pointsEarned < 0 ? 0 : pointsEarned;
CreditScoreStorage.creditPoints.add(String.valueOf(points));
CreditScoreStorage.redeemedPoints.add("0");
}

// Update scheme completion
for(int i=0; i<SchemeCompletionStorage.customerId.size(); i++){
if(SchemeCompletionStorage.customerId.get(i).equals(id) &&
SchemeCompletionStorage.schemeId.get(i).equals(scheme)){
int paid = 0;
int total = 0;
try {
paid = Integer.parseInt(SchemeCompletionStorage.paidInstallments.get(i)) + 1;
total = Integer.parseInt(SchemeCompletionStorage.totalInstallments.get(i));
} catch(NumberFormatException e){}
SchemeCompletionStorage.paidInstallments.set(i, String.valueOf(paid));

if(paid == total){
SchemeCompletionStorage.completionStatus.set(i, "Completed");
SchemeCompletionStorage.completionDate.set(i, date);
System.out.println("\n🎉🎉🎉 CONGRATULATIONS! 🎉🎉🎉");
System.out.println("You have completed all " + total + " installments!");
System.out.println("Your scheme is now COMPLETED!");
System.out.println("Please visit 'Purchase Gold After Maturity' option to get your gold!");

if(SchemeCompletionStorage.notified.get(i).equals("No")){
System.out.println("\n📧 Notification Sent: Scheme completion email will be sent to your registered email.");
SchemeCompletionStorage.notified.set(i, "Yes");
}
}
break;
}
}

System.out.println("✅ Payment Successful!");
if(discount > 0){
System.out.println("You saved ₹" + (amount - actualAmount) + " with special offer!");
}

System.out.println("\n📊 UPDATED CREDIT SCORE & CREDIT POINTS 📊");
System.out.println("=====================================");
for(int i=0; i<CreditScoreStorage.customerId.size(); i++){
if(CreditScoreStorage.customerId.get(i).equals(id)){
System.out.println("Customer ID: " + CreditScoreStorage.customerId.get(i));
System.out.println("Customer Name: " + CreditScoreStorage.customerName.get(i));
System.out.println("Credit Score: " + CreditScoreStorage.creditScore.get(i));
System.out.println("Rating: " + CreditScoreStorage.rating.get(i));
String points = (CreditScoreStorage.creditPoints.size() > i) ? CreditScoreStorage.creditPoints.get(i) : "0";
String redeemed = (CreditScoreStorage.redeemedPoints.size() > i) ? CreditScoreStorage.redeemedPoints.get(i) : "0";
System.out.println("⭐ CREDIT POINTS EARNED: " + points + " ⭐");
System.out.println("⭐ CREDIT POINTS REDEEMED: " + redeemed + " ⭐");
System.out.println("   (Credit Points can ONLY be redeemed for GIFTS!)");
System.out.println("💡 Tip: Pay before 5th of month to earn 50 points!");
break;
}
}
System.out.println("=====================================");
}
/* VIEW PAYMENT HISTORY */
void viewPaymentHistory(){
System.out.println("\n------ PAYMENT HISTORY ------");
System.out.print("Enter Customer ID : ");
String cid = sc.nextLine();
System.out.print("Enter Customer Name : ");
String cname = sc.nextLine();

boolean found = false;
System.out.println("\n-----------------------------------------------------------------");
System.out.printf("%-5s %-10s %-10s %-10s %-10s %-10s\n",
"No","CustID","Scheme","Amount","Date","Method");
System.out.println("-----------------------------------------------------------------");
for(int i=0;i<paymentHistory.size();i++){
String p[] = paymentHistory.get(i);
if(p[0].equals(cid)){
System.out.printf("%-5d %-10s %-10s %-10s %-10s %-10s\n",
(i+1),p[0],p[1],p[2],p[3],p[4]);
found = true;
}
}
if(!found){
System.out.println("No Payment Records Found for Customer ID: " + cid);
}
System.out.println("-----------------------------------------------------------------");
}
/* CHECK STATUS */
void checkStatus(){
System.out.println("\n------ CHIT STATUS ------");
System.out.print("Customer ID : ");
String cid = sc.nextLine();
System.out.print("Scheme ID : ");
String sid = sc.nextLine();
int duration=0;
for(int i=0;i<SchemeStorage.schemeId.size();i++){
if(SchemeStorage.schemeId.get(i).equals(sid)){
try {
duration=Integer.parseInt(SchemeStorage.duration.get(i));
} catch(NumberFormatException e) {
System.out.println("Invalid duration format!");
return;
}
}
}
int paid=0;
for(int i=0;i<paymentHistory.size();i++){
if(paymentHistory.get(i)[0].equals(cid) &&
paymentHistory.get(i)[1].equals(sid)){
paid++;
}
}
int remaining = duration - paid;
System.out.println("Total Installments : "+duration);
System.out.println("Paid Installments : "+paid);
System.out.println("Remaining Installments : "+remaining);

for(int i=0; i<SchemeCompletionStorage.customerId.size(); i++){
if(SchemeCompletionStorage.customerId.get(i).equals(cid) &&
SchemeCompletionStorage.schemeId.get(i).equals(sid)){
if(SchemeCompletionStorage.completionStatus.get(i).equals("Completed")){
System.out.println("🎉 Status : COMPLETED on " + SchemeCompletionStorage.completionDate.get(i));
} else {
System.out.println("Status : ACTIVE");
}
break;
}
}
}
/* PURCHASE GOLD - WITH DISCOUNT APPLIED TO PRICE */
void purchaseGold(){
System.out.println("\n------ PURCHASE GOLD ------");
System.out.print("Customer ID : ");
String cid = sc.nextLine();
System.out.print("Customer Name : ");
String cname = sc.nextLine();
System.out.print("Total Amount Paid : ");
double total = 0;
try {
total = sc.nextDouble();
} catch(InputMismatchException e) {
System.out.println("Invalid amount format!");
sc.nextLine();
return;
}
sc.nextLine();

boolean isCompleted = false;
for(int i=0; i<SchemeCompletionStorage.customerId.size(); i++){
if(SchemeCompletionStorage.customerId.get(i).equals(cid) &&
SchemeCompletionStorage.completionStatus.get(i).equals("Completed")){
isCompleted = true;
break;
}
}

if(!isCompleted){
System.out.println("\n⚠️ Note: Your scheme is not yet completed.");
System.out.print("Do you still want to purchase gold? (yes/no): ");
String decision = sc.nextLine();
if(!decision.equalsIgnoreCase("yes")){
System.out.println("Please complete all installments first!");
return;
}
}

System.out.println("\n--- Current Gold Charges (Set by Admin) ---");
System.out.println("Gold Rate Per Gram : ₹" + SchemeStorage.goldRatePerGram);
System.out.println("Making Charge Percentage : " + SchemeStorage.makingChargePercentage + "%");
System.out.println("Melting Loss Percentage : " + SchemeStorage.meltingLossPercentage + "%");

double makingChargePercent = SchemeStorage.makingChargePercentage;
double discountPercentForGold = 0;
String appliedOfferName = "";

for(int i=0; i<OfferStorage.offerId.size(); i++){
if(OfferStorage.offerStatus.get(i).equalsIgnoreCase("Active")){
try{
LocalDate today = LocalDate.now();
LocalDate from = LocalDate.parse(OfferStorage.validFrom.get(i), 
DateTimeFormatter.ofPattern("dd-MM-yyyy"));
LocalDate to = LocalDate.parse(OfferStorage.validTo.get(i), 
DateTimeFormatter.ofPattern("dd-MM-yyyy"));

if((today.isEqual(from) || today.isAfter(from)) && 
(today.isEqual(to) || today.isBefore(to))){

if(OfferStorage.offerType.get(i).equalsIgnoreCase("making_charge")){
System.out.println("🎉 Special Offer: No Making Charges Applicable!");
makingChargePercent = 0;
appliedOfferName = OfferStorage.offerName.get(i);
} else if(OfferStorage.offerType.get(i).equalsIgnoreCase("discount") || 
OfferStorage.offerType.get(i).equalsIgnoreCase("festival_bonus")){
discountPercentForGold = Double.parseDouble(OfferStorage.discountPercentage.get(i));
System.out.println("🎉 Special Offer: " + OfferStorage.offerName.get(i) + 
" - " + discountPercentForGold + "% discount on total amount!");
appliedOfferName = OfferStorage.offerName.get(i);
}
}
} catch(Exception e){
}
}
}

double goldWeight = total / SchemeStorage.goldRatePerGram;
double makingChargeAmount = (goldWeight * makingChargePercent) / 100;
double meltingLossAmount = (goldWeight * SchemeStorage.meltingLossPercentage) / 100;
double finalGoldWeight = goldWeight - makingChargeAmount - meltingLossAmount;

double discountedTotal = total;
if(discountPercentForGold > 0){
discountedTotal = total - (total * discountPercentForGold / 100);
System.out.println("\n💰 DISCOUNT APPLIED TO PURCHASE! 💰");
System.out.println("Original Amount: ₹" + total);
System.out.println("Discount (" + discountPercentForGold + "%): -₹" + (total * discountPercentForGold / 100));
System.out.println("Discounted Amount: ₹" + discountedTotal);
}

double discountedGoldWeight = discountedTotal / SchemeStorage.goldRatePerGram;
double discountedFinalGoldWeight = discountedGoldWeight - makingChargeAmount - meltingLossAmount;

System.out.println("\n--- Gold Calculation ---");
System.out.printf("Total Amount Paid : ₹%.2f\n", total);
if(discountPercentForGold > 0){
System.out.printf("Amount After Offer Discount : ₹%.2f\n", discountedTotal);
}
System.out.printf("Gold Weight (before charges) : %.4f grams\n", discountPercentForGold > 0 ? discountedGoldWeight : goldWeight);
if(makingChargePercent == 0){
System.out.println("Making Charge Deduction : ₹0 (Offer Applied!)");
} else {
System.out.printf("Making Charge Deduction : %.4f grams\n", makingChargeAmount);
}
System.out.printf("Melting Loss Deduction : %.4f grams\n", meltingLossAmount);
System.out.printf("Final Gold Allocated : %.4f grams\n", discountPercentForGold > 0 ? discountedFinalGoldWeight : finalGoldWeight);

System.out.print("\nDo you want to purchase this gold? (yes/no): ");
String decision = sc.nextLine();
if(decision.equalsIgnoreCase("yes")) {
System.out.println("\n🎉 Congratulations! 🎉");
if(appliedOfferName.length() > 0){
System.out.println("🎁 Offer Applied: " + appliedOfferName);
if(discountPercentForGold > 0){
System.out.println("You saved ₹" + (total - discountedTotal) + " with this offer!");
}
}
System.out.printf("You have successfully purchased %.4f grams of gold.\n", discountPercentForGold > 0 ? discountedFinalGoldWeight : finalGoldWeight);
System.out.println("Thank you for choosing our Gold Chit System!");
System.out.println("Your invoice will be generated shortly.");

try {
File invoiceDir = new File("txt_invoices");
if (!invoiceDir.exists()) invoiceDir.mkdir();

String invoiceFile = "txt_invoices/PURCHASE_INVOICE_" + cid + "_" + System.currentTimeMillis() + ".txt";
PrintWriter writer = new PrintWriter(new FileWriter(invoiceFile));

writer.println("========================================");
writer.println("     GOLD CHIT MANAGEMENT SYSTEM        ");
writer.println("          PURCHASE INVOICE              ");
writer.println("========================================");
writer.println("Invoice Date: " + LocalDate.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy")));
writer.println("Invoice Number: INV" + System.currentTimeMillis());
writer.println("----------------------------------------");
writer.println("CUSTOMER DETAILS:");
writer.println("  Customer ID: " + cid);
writer.println("  Customer Name: " + cname);
writer.println("----------------------------------------");
writer.println("PURCHASE DETAILS:");
writer.println("  Total Amount Paid: ₹" + String.format("%.2f", total));
if(discountPercentForGold > 0){
writer.println("  Discount Applied: " + discountPercentForGold + "%");
writer.println("  Discounted Amount: ₹" + String.format("%.2f", discountedTotal));
}
writer.println("  Gold Rate: ₹" + String.format("%.2f", SchemeStorage.goldRatePerGram) + "/gram");
writer.println("  Final Gold Allocated: " + String.format("%.4f grams", discountPercentForGold > 0 ? discountedFinalGoldWeight : finalGoldWeight));
writer.println("----------------------------------------");
writer.println("Thank you for choosing Gold Chit System!");
writer.println("This is a system generated invoice.");
writer.println("========================================");
writer.close();

System.out.println("📄 Purchase invoice saved: " + invoiceFile);
} catch (Exception e) {
System.out.println("Note: Could not generate auto-invoice: " + e.getMessage());
}

System.out.println("\n⭐ SYSTEM RATING ⭐");
System.out.println("Please rate our Gold Chit System (1-5 stars):");
System.out.println("1 - Very Poor");
System.out.println("2 - Poor");
System.out.println("3 - Average");
System.out.println("4 - Good");
System.out.println("5 - Excellent");
System.out.print("Your rating: ");
int rating = 0;
try {
rating = sc.nextInt();
} catch(InputMismatchException e) {
System.out.println("Invalid rating! Setting default rating 3.");
rating = 3;
sc.nextLine();
}
sc.nextLine();
System.out.print("Your feedback (optional): ");
String feedback = sc.nextLine();
String currentDate = LocalDate.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy"));

SystemRatingStorage.customerId.add(cid);
SystemRatingStorage.customerName.add(cname);
SystemRatingStorage.rating.add(String.valueOf(rating));
SystemRatingStorage.feedback.add(feedback.isEmpty() ? "No feedback provided" : feedback);
SystemRatingStorage.ratingDate.add(currentDate);

System.out.println("\n✅ Thank you for your rating!");
System.out.println("Your feedback helps us improve our services!");

} else if(decision.equalsIgnoreCase("no")) {
System.out.println("\nThank you for checking. You can purchase later.");
System.out.println("Your funds are safe in your account.");
} else {
System.out.println("\nInvalid input. Please enter yes or no.");
}
}

/* DOWNLOAD INVOICE AND RECEIPT AS TEXT FILES */
void downloadInvoice(){
System.out.println("\n------ DOWNLOAD TEXT DOCUMENTS ------");
System.out.println("1. Download Invoice (TXT)");
System.out.println("2. Download Receipt (TXT)");
System.out.println("3. Download Both (TXT)");
System.out.print("Enter Choice : ");
int c = 0;
try {
c = sc.nextInt();
} catch(InputMismatchException e) {
System.out.println("Invalid choice!");
sc.nextLine();
return;
}
sc.nextLine();

if(c == 1 || c == 3){
generateInvoiceTXT();
}
if(c == 2 || c == 3){
generateReceiptTXT();
}
}

void generateInvoiceTXT(){
try {
System.out.println("\n------ INVOICE DETAILS ------");
System.out.print("Enter Customer ID : ");
String cid = sc.nextLine();
System.out.print("Enter Customer Name : ");
String cname = sc.nextLine();
System.out.print("Enter Scheme ID : ");
String sid = sc.nextLine();

double totalPaid = 0;
for(int i = 0; i < PaymentStorage.customerId.size(); i++){
if(PaymentStorage.customerId.get(i).equals(cid)){
try {
totalPaid += Double.parseDouble(PaymentStorage.paymentAmount.get(i));
} catch(NumberFormatException e) {}
}
}

File txtDir = new File("txt_invoices");
if(!txtDir.exists()) txtDir.mkdir();

String filename = "txt_invoices/INVOICE_" + cid + "_" + System.currentTimeMillis() + ".txt";
PrintWriter writer = new PrintWriter(new FileWriter(filename));

writer.println("========================================");
writer.println("     GOLD CHIT MANAGEMENT SYSTEM        ");
writer.println("             INVOICE                    ");
writer.println("========================================");
writer.println("Invoice Date: " + LocalDate.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy")));
writer.println("Invoice #: INV" + System.currentTimeMillis());
writer.println("----------------------------------------");
writer.println("CUSTOMER DETAILS:");
writer.println("  Customer ID: " + cid);
writer.println("  Customer Name: " + cname);
writer.println("  Scheme ID: " + sid);
writer.println("----------------------------------------");
writer.println("GOLD CALCULATION:");
writer.println("  Total Amount Paid: ₹" + String.format("%.2f", totalPaid));
writer.println("  Gold Rate Per Gram: ₹" + String.format("%.2f", SchemeStorage.goldRatePerGram));

double goldWeight = totalPaid / SchemeStorage.goldRatePerGram;
double makingChargeAmount = (goldWeight * SchemeStorage.makingChargePercentage) / 100;
double meltingLossAmount = (goldWeight * SchemeStorage.meltingLossPercentage) / 100;
double finalGoldWeight = goldWeight - makingChargeAmount - meltingLossAmount;

writer.println("  Gross Gold Weight: " + String.format("%.4f grams", goldWeight));
writer.println("  Making Charges (" + SchemeStorage.makingChargePercentage + "%): " + String.format("%.4f grams", makingChargeAmount));
writer.println("  Melting Loss (" + SchemeStorage.meltingLossPercentage + "%): " + String.format("%.4f grams", meltingLossAmount));
writer.println("  FINAL GOLD ALLOCATED: " + String.format("%.4f grams", finalGoldWeight));
writer.println("----------------------------------------");
writer.println("Thank you for choosing Gold Chit System!");
writer.println("This is a system generated invoice.");
writer.println("========================================");
writer.close();

System.out.println("\n✅ INVOICE GENERATED SUCCESSFULLY!");
System.out.println("📄 Saved as: " + filename);
System.out.println("📍 Location: " + new File(filename).getAbsolutePath());

} catch(Exception e){
System.out.println("Error generating invoice: " + e.getMessage());
}
}

void generateReceiptTXT(){
try {
System.out.println("\n------ RECEIPT DETAILS ------");
System.out.print("Enter Customer ID : ");
String cid = sc.nextLine();
System.out.print("Enter Customer Name : ");
String cname = sc.nextLine();

String latestPayment = "0";
String latestDate = "";
String latestMethod = "";
String latestScheme = "";

for(int i = PaymentStorage.customerId.size() - 1; i >= 0; i--){
if(PaymentStorage.customerId.get(i).equals(cid)){
latestPayment = PaymentStorage.paymentAmount.get(i);
latestDate = PaymentStorage.paymentDate.get(i);
latestMethod = PaymentStorage.paymentMethod.get(i);
latestScheme = PaymentStorage.schemeId.get(i);
break;
}
}

if(latestPayment.equals("0")){
System.out.println("No payment records found for this customer!");
return;
}

File txtDir = new File("txt_receipts");
if(!txtDir.exists()) txtDir.mkdir();

String filename = "txt_receipts/RECEIPT_" + cid + "_" + System.currentTimeMillis() + ".txt";
PrintWriter writer = new PrintWriter(new FileWriter(filename));

writer.println("========================================");
writer.println("     GOLD CHIT MANAGEMENT SYSTEM        ");
writer.println("           PAYMENT RECEIPT              ");
writer.println("========================================");
writer.println("Receipt Date: " + LocalDate.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy")));
writer.println("Receipt #: RCP" + System.currentTimeMillis());
writer.println("----------------------------------------");
writer.println("CUSTOMER DETAILS:");
writer.println("  Customer ID: " + cid);
writer.println("  Customer Name: " + cname);
writer.println("  Scheme ID: " + latestScheme);
writer.println("----------------------------------------");
writer.println("PAYMENT DETAILS:");
writer.println("  Payment Amount: ₹" + latestPayment);
writer.println("  Payment Method: " + latestMethod);
writer.println("  Payment Date: " + latestDate);
writer.println("  Transaction ID: TXN" + System.currentTimeMillis());
writer.println("  Payment Status: SUCCESSFUL");
writer.println("----------------------------------------");
writer.println("Thank you for your payment!");
writer.println("This is a system generated receipt.");
writer.println("========================================");
writer.close();

System.out.println("\n✅ RECEIPT GENERATED SUCCESSFULLY!");
System.out.println("📄 Saved as: " + filename);
System.out.println("📍 Location: " + new File(filename).getAbsolutePath());

} catch(Exception e){
System.out.println("Error generating receipt: " + e.getMessage());
}
}

/* SCHEME RECOMMENDATION SYSTEM */
void getSchemeRecommendation(){
System.out.println("\n🎯 SMART SCHEME RECOMMENDATION SYSTEM");
System.out.println("====================================");
System.out.print("Enter your age: ");
int age = 0;
try {
age = sc.nextInt();
} catch(InputMismatchException e) {
System.out.println("Invalid age input!");
sc.nextLine();
return;
}
System.out.print("Enter your monthly budget (₹): ");
double budget = 0;
try {
budget = sc.nextDouble();
} catch(InputMismatchException e) {
System.out.println("Invalid budget input!");
sc.nextLine();
return;
}
sc.nextLine();

System.out.println("\n📊 Analyzing your profile...");
System.out.println("Age: " + age + " years");
System.out.println("Budget: ₹" + budget + "/month");
System.out.println("====================================");

ArrayList<String[]> recommendedSchemes = new ArrayList<>();

for(int i=0; i<SchemeStorage.schemeId.size(); i++){
if(SchemeStorage.status.get(i).equalsIgnoreCase("Active")){
String schemeName = SchemeStorage.schemeName.get(i);
String schemeType = SchemeStorage.schemeType.get(i);
int duration = 0;
try {
duration = Integer.parseInt(SchemeStorage.duration.get(i));
} catch(NumberFormatException e) {
continue;
}
double monthlyAmount = 0;

if(schemeType.equalsIgnoreCase("Fixed")){
try {
monthlyAmount = Double.parseDouble(SchemeStorage.monthlyAmount.get(i));
} catch(NumberFormatException e) {
continue;
}
} else {
try {
monthlyAmount = (Double.parseDouble(SchemeStorage.minAmount.get(i)) + 
Double.parseDouble(SchemeStorage.maxAmount.get(i))) / 2;
} catch(NumberFormatException e) {
continue;
}
}

double budgetCompatibility = 0;
if(monthlyAmount <= budget){
budgetCompatibility = (monthlyAmount / budget) * 100;
} else {
budgetCompatibility = 0;
}

double ageCompatibility = 0;
if(age >= 60){
if(duration <= 12) ageCompatibility = 95;
else if(duration <= 24) ageCompatibility = 70;
else ageCompatibility = 40;
} else if(age >= 40){
if(duration <= 12) ageCompatibility = 80;
else if(duration <= 24) ageCompatibility = 90;
else ageCompatibility = 85;
} else {
if(duration <= 12) ageCompatibility = 70;
else if(duration <= 24) ageCompatibility = 85;
else ageCompatibility = 95;
}

double overallScore = (budgetCompatibility + ageCompatibility) / 2;

if(overallScore > 50){
String[] rec = {schemeName, schemeType, String.valueOf(duration), 
String.valueOf(monthlyAmount), String.valueOf(overallScore)};
recommendedSchemes.add(rec);
}
}
}

for(int i=0; i<recommendedSchemes.size()-1; i++){
for(int j=0; j<recommendedSchemes.size()-i-1; j++){
double score1 = Double.parseDouble(recommendedSchemes.get(j)[4]);
double score2 = Double.parseDouble(recommendedSchemes.get(j+1)[4]);
if(score1 < score2){
String[] temp = recommendedSchemes.get(j);
recommendedSchemes.set(j, recommendedSchemes.get(j+1));
recommendedSchemes.set(j+1, temp);
}
}
}

System.out.println("\n🏆 TOP RECOMMENDED SCHEMES FOR YOU:");
System.out.println("====================================");
if(recommendedSchemes.size() == 0){
System.out.println("No suitable schemes found for your budget.");
System.out.println("Try adjusting your budget or check back later for new schemes.");
} else {
System.out.printf("%-3s %-20s %-10s %-10s %-12s %-10s\n", 
"Rank", "Scheme Name", "Type", "Duration", "Monthly (₹)", "Match %");
System.out.println("----------------------------------------------------------------");
for(int i=0; i<Math.min(3, recommendedSchemes.size()); i++){
String[] rec = recommendedSchemes.get(i);
System.out.printf("%-3d %-20s %-10s %-10s ₹%-11s %.0f%%\n",
(i+1),
rec[0].length()>18?rec[0].substring(0,15)+"...":rec[0],
rec[1],
rec[2] + "m",
rec[3],
Double.parseDouble(rec[4]));
}
System.out.println("----------------------------------------------------------------");
System.out.println("\n💡 Recommendation: " + recommendedSchemes.get(0)[0] + " is the best match for you!");
System.out.println("   Why? This scheme fits your budget perfectly and matches your age profile.");
}
}

/* VIEW SPECIAL OFFERS AND APPLY DISCOUNT */
void viewAndApplySpecialOffers(){
System.out.println("\n🎁 SPECIAL OFFERS & DISCOUNTS 🎁");
System.out.println("====================================");
if(OfferStorage.offerId.size() == 0){
System.out.println("No active offers at the moment.");
System.out.println("Check back later for exciting offers!");
return;
}

LocalDate today = LocalDate.now();
boolean hasActiveOffer = false;
ArrayList<String[]> activeOffers = new ArrayList<>();

for(int i=0; i<OfferStorage.offerId.size(); i++){
if(OfferStorage.offerStatus.get(i).equalsIgnoreCase("Active")){
try{
LocalDate from = LocalDate.parse(OfferStorage.validFrom.get(i), 
DateTimeFormatter.ofPattern("dd-MM-yyyy"));
LocalDate to = LocalDate.parse(OfferStorage.validTo.get(i), 
DateTimeFormatter.ofPattern("dd-MM-yyyy"));

if((today.isEqual(from) || today.isAfter(from)) && 
(today.isEqual(to) || today.isBefore(to))){
hasActiveOffer = true;
System.out.println("\n📢 " + OfferStorage.offerName.get(i));
System.out.println("   Offer ID: " + OfferStorage.offerId.get(i));
System.out.println("   Type: " + OfferStorage.offerType.get(i).replace("_", " ").toUpperCase());
System.out.println("   Discount: " + OfferStorage.discountPercentage.get(i) + "% OFF");
System.out.println("   Valid: " + OfferStorage.validFrom.get(i) + " to " + OfferStorage.validTo.get(i));
if(OfferStorage.applicableSchemes.get(i).equalsIgnoreCase("ALL")){
System.out.println("   Applicable: ALL SCHEMES");
} else {
System.out.println("   Applicable: Schemes " + OfferStorage.applicableSchemes.get(i));
}
String[] offer = {OfferStorage.offerId.get(i), OfferStorage.offerName.get(i), 
OfferStorage.discountPercentage.get(i), OfferStorage.applicableSchemes.get(i)};
activeOffers.add(offer);
}
} catch(Exception e){
}
}
}

if(!hasActiveOffer){
System.out.println("No active offers at the moment.");
System.out.println("Check back later for exciting offers!");
return;
}

System.out.println("\n====================================");
System.out.print("Do you want to apply any offer to your purchase? (yes/no): ");
String apply = sc.nextLine();
if(apply.equalsIgnoreCase("yes")){
System.out.print("Enter Offer ID to apply: ");
String offerId = sc.nextLine();

boolean offerFound = false;
String discountPercent = "0";
String applicableSchemes = "";

for(String[] offer : activeOffers){
if(offer[0].equals(offerId)){
discountPercent = offer[2];
applicableSchemes = offer[3];
offerFound = true;
break;
}
}

if(!offerFound){
System.out.println("Invalid Offer ID!");
return;
}

System.out.print("Enter Scheme ID for purchase: ");
String schemeId = sc.nextLine();

boolean schemeApplicable = false;
if(applicableSchemes.equalsIgnoreCase("ALL")){
schemeApplicable = true;
} else {
String[] schemes = applicableSchemes.split(",");
for(String s : schemes){
if(s.trim().equals(schemeId)){
schemeApplicable = true;
break;
}
}
}

if(!schemeApplicable){
System.out.println("This offer is not applicable to the selected scheme!");
return;
}

System.out.print("Enter purchase amount (₹): ");
double amount = 0;
try {
amount = sc.nextDouble();
} catch(InputMismatchException e) {
System.out.println("Invalid amount!");
sc.nextLine();
return;
}
sc.nextLine();

double discount = Double.parseDouble(discountPercent);
double discountedAmount = amount - (amount * discount / 100);

System.out.println("\n💰 OFFER APPLIED SUCCESSFULLY! 💰");
System.out.println("Original Amount: ₹" + amount);
System.out.println("Discount (" + discount + "%): -₹" + (amount * discount / 100));
System.out.println("====================================");
System.out.println("Final Amount Payable: ₹" + discountedAmount);
System.out.println("You saved ₹" + (amount - discountedAmount) + "!");

System.out.println("\n✅ Proceed to payment with discounted amount: ₹" + discountedAmount);
}
}
/* REDEEM CREDIT POINTS FOR GIFTS - FIXED VERSION */
void redeemCreditPointsForGifts(){
    System.out.println("\n🎁 REDEEM CREDIT POINTS FOR GIFTS 🎁");
    System.out.println("=====================================");
    
    // First, let's see what customer IDs exist in the system
    System.out.println("\n📊 DEBUG INFORMATION:");
    System.out.println("Logged in Customer ID: '" + loggedInCustomerId + "'");
    System.out.println("Logged in Customer Name: '" + loggedInCustomerName + "'");
    System.out.println("\nCredit Records in System:");
    for(int i=0; i<CreditScoreStorage.customerId.size(); i++){
        System.out.println("  Customer ID: '" + CreditScoreStorage.customerId.get(i) + 
                           "' | Name: '" + CreditScoreStorage.customerName.get(i) + 
                           "' | Points: " + CreditScoreStorage.creditPoints.get(i));
    }
    System.out.println("=====================================\n");
    
    int myPoints = 0;
    boolean foundCustomer = false;
    String foundCustomerId = "";
    
    // Method 1: Try to find by logged in Customer ID
    for(int i=0; i<CreditScoreStorage.customerId.size(); i++){
        String storedId = CreditScoreStorage.customerId.get(i);
        if(storedId.equals(loggedInCustomerId)){
            foundCustomer = true;
            foundCustomerId = storedId;
            if(CreditScoreStorage.creditPoints.size() > i){
                try {
                    myPoints = Integer.parseInt(CreditScoreStorage.creditPoints.get(i));
                } catch(NumberFormatException e) {
                    myPoints = 0;
                }
            }
            break;
        }
    }
    
    // Method 2: If not found, try to find by name
    if(!foundCustomer){
        for(int i=0; i<CreditScoreStorage.customerName.size(); i++){
            if(CreditScoreStorage.customerName.get(i).equals(loggedInCustomerName)){
                foundCustomer = true;
                foundCustomerId = CreditScoreStorage.customerId.get(i);
                if(CreditScoreStorage.creditPoints.size() > i){
                    try {
                        myPoints = Integer.parseInt(CreditScoreStorage.creditPoints.get(i));
                    } catch(NumberFormatException e) {
                        myPoints = 0;
                    }
                }
                break;
            }
        }
    }
    
    // Method 3: If still not found, ask user to enter Customer ID
    if(!foundCustomer){
        System.out.println("⚠️ Could not find credit profile for logged in customer!");
        System.out.print("Enter your Customer ID (as used during payment): ");
        String manualCustomerId = sc.nextLine();
        
        for(int i=0; i<CreditScoreStorage.customerId.size(); i++){
            if(CreditScoreStorage.customerId.get(i).equals(manualCustomerId)){
                foundCustomer = true;
                foundCustomerId = manualCustomerId;
                if(CreditScoreStorage.creditPoints.size() > i){
                    try {
                        myPoints = Integer.parseInt(CreditScoreStorage.creditPoints.get(i));
                    } catch(NumberFormatException e) {
                        myPoints = 0;
                    }
                }
                break;
            }
        }
    }
    
    if(!foundCustomer){
        System.out.println("\n❌ No credit profile found!");
        System.out.println("Please make a payment first to earn credit points.");
        System.out.println("Use the same Customer ID for both payment and redemption.");
        return;
    }
    
    System.out.println("\n✅ Found Credit Profile!");
    System.out.println("   Customer ID: " + foundCustomerId);
    System.out.println("   Credit Points: " + myPoints);
    System.out.println("💰 You have " + myPoints + " Credit Points 💰");
    System.out.println("=====================================");
    
    if(myPoints <= 0){
        System.out.println("\n❌ You don't have any credit points!");
        System.out.println("Make a payment first to earn credit points.");
        System.out.println("💡 Tip: Pay before 5th of month to earn 50 points!");
        return;
    }
    
    // Display available gifts
    if(GiftStorage.giftId.size() == 0){
        System.out.println("No gifts available at the moment.");
        return;
    }
    
    System.out.println("\n🎁 AVAILABLE GIFTS 🎁");
    System.out.println("--------------------------------------------------------------------------------------------------------------");
    System.out.printf("%-3s %-10s %-25s %-12s %-15s %-30s\n", 
    "Sl No", "Gift ID", "Gift Name", "Points", "Type", "Description");
    System.out.println("--------------------------------------------------------------------------------------------------------------");
    
    int slNo = 1;
    ArrayList<String[]> availableGifts = new ArrayList<>();
    for(int i=0; i<GiftStorage.giftId.size(); i++){
        if(GiftStorage.giftStatus.get(i).equalsIgnoreCase("Active")){
            int pointsRequired = 0;
            try {
                pointsRequired = Integer.parseInt(GiftStorage.pointsRequired.get(i));
            } catch(NumberFormatException e) {
                continue;
            }
            System.out.printf("%-3d %-10s %-25s %-12s %-15s %-30s\n",
            slNo,
            GiftStorage.giftId.get(i),
            GiftStorage.giftName.get(i).length()>23?GiftStorage.giftName.get(i).substring(0,20)+"...":GiftStorage.giftName.get(i),
            pointsRequired,
            GiftStorage.giftType.get(i),
            GiftStorage.giftDescription.get(i).length()>28?GiftStorage.giftDescription.get(i).substring(0,25)+"...":GiftStorage.giftDescription.get(i));
            String[] gift = {GiftStorage.giftId.get(i), GiftStorage.giftName.get(i), 
                            GiftStorage.pointsRequired.get(i), GiftStorage.giftType.get(i),
                            GiftStorage.giftDescription.get(i)};
            availableGifts.add(gift);
            slNo++;
        }
    }
    System.out.println("--------------------------------------------------------------------------------------------------------------");
    
    if(availableGifts.size() == 0){
        System.out.println("No active gifts available!");
        return;
    }
    
    System.out.print("\nEnter Gift ID to redeem (or 0 to cancel): ");
    String giftId = sc.nextLine().trim();
    if(giftId.equals("0")){
        System.out.println("Redemption cancelled.");
        return;
    }
    
    String selectedGiftName = "";
    int pointsRequired = 0;
    String giftType = "";
    String giftDesc = "";
    boolean giftFound = false;
    for(String[] gift : availableGifts){
        if(gift[0].equals(giftId)){
            selectedGiftName = gift[1];
            try {
                pointsRequired = Integer.parseInt(gift[2]);
            } catch(NumberFormatException e) {
                pointsRequired = 0;
            }
            giftType = gift[3];
            giftDesc = gift[4];
            giftFound = true;
            break;
        }
    }
    
    if(!giftFound){
        System.out.println("Invalid Gift ID!");
        return;
    }
    
    if(myPoints < pointsRequired){
        System.out.println("\n❌ You don't have enough credit points!");
        System.out.println("Required: " + pointsRequired + " points");
        System.out.println("Your points: " + myPoints);
        System.out.println("Shortage: " + (pointsRequired - myPoints) + " points");
        System.out.println("Make more on-time payments to earn points!");
        System.out.println("💡 Tip: Pay before 5th of month to earn 50 points!");
        return;
    }
    
    System.out.println("\n🎁 REDEMPTION DETAILS 🎁");
    System.out.println("Gift: " + selectedGiftName);
    System.out.println("Type: " + giftType);
    System.out.println("Description: " + giftDesc);
    System.out.println("Points Required: " + pointsRequired);
    System.out.println("Your Points Before: " + myPoints);
    System.out.println("Points After Redemption: " + (myPoints - pointsRequired));
    
    System.out.print("\nConfirm redemption? (yes/no): ");
    String confirm = sc.nextLine();
    if(!confirm.equalsIgnoreCase("yes")){
        System.out.println("Redemption cancelled.");
        return;
    }
    
    // Update points - find the correct index
    for(int i=0; i<CreditScoreStorage.customerId.size(); i++){
        if(CreditScoreStorage.customerId.get(i).equals(foundCustomerId)){
            int currentPoints = 0;
            try {
                currentPoints = Integer.parseInt(CreditScoreStorage.creditPoints.get(i));
            } catch(NumberFormatException e) {}
            int newPoints = currentPoints - pointsRequired;
            if(newPoints < 0) newPoints = 0;
            CreditScoreStorage.creditPoints.set(i, String.valueOf(newPoints));
            
            int redeemedSoFar = 0;
            if(CreditScoreStorage.redeemedPoints.size() > i){
                try {
                    redeemedSoFar = Integer.parseInt(CreditScoreStorage.redeemedPoints.get(i));
                } catch(NumberFormatException e) {}
            }
            CreditScoreStorage.redeemedPoints.set(i, String.valueOf(redeemedSoFar + pointsRequired));
            
            // Update credit score after redemption
            int total = 0;
            int late = 0;
            try {
                total = Integer.parseInt(CreditScoreStorage.totalPayments.get(i));
                late = Integer.parseInt(CreditScoreStorage.latePayments.get(i));
            } catch(NumberFormatException e){}
            
            if(total > 0){
                double onTimePercentage = ((total - late) * 100.0) / total;
                int newScore = 700;
                String rating = "⭐⭐⭐";
                if(onTimePercentage >= 95){
                    newScore = 900;
                    rating = "⭐⭐⭐⭐⭐";
                } else if(onTimePercentage >= 85){
                    newScore = 800;
                    rating = "⭐⭐⭐⭐";
                } else if(onTimePercentage >= 70){
                    newScore = 700;
                    rating = "⭐⭐⭐";
                } else if(onTimePercentage >= 50){
                    newScore = 600;
                    rating = "⭐⭐";
                } else {
                    newScore = 500;
                    rating = "⭐";
                }
                CreditScoreStorage.creditScore.set(i, String.valueOf(newScore));
                CreditScoreStorage.rating.set(i, rating);
            }
            break;
        }
    }
    
    String currentDate = LocalDate.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy"));
    RedeemedGiftsStorage.customerId.add(foundCustomerId);
    RedeemedGiftsStorage.giftId.add(giftId);
    RedeemedGiftsStorage.giftName.add(selectedGiftName);
    RedeemedGiftsStorage.pointsUsed.add(String.valueOf(pointsRequired));
    RedeemedGiftsStorage.redemptionDate.add(currentDate);
    RedeemedGiftsStorage.redemptionStatus.add("Completed");
    
    System.out.println("\n🎉🎉🎉 CONGRATULATIONS! 🎉🎉🎉");
    System.out.println("You have successfully redeemed: " + selectedGiftName);
    System.out.println("Points Used: " + pointsRequired);
    System.out.println("Redemption Date: " + currentDate);
    System.out.println("\n💝 Thank you for being a valued customer!");
    
    DataManager.saveAllData();
}
void chatbotAssistant(){
System.out.println("\n🤖 CHITFUND CHATBOT ASSISTANT 🤖");
System.out.println("=================================");
System.out.println("Hello! I'm your virtual assistant.");
System.out.println("Ask me anything about our gold chit system.");
System.out.println("Type 'menu' to see all topics or 'exit' to quit.");
System.out.println("=================================");

while(true){
System.out.print("\n💬 You: ");
String query = sc.nextLine().toLowerCase().trim();

if(query.equals("exit")){
System.out.println("🤖 Bot: Thank you for chatting! Have a great day!");
break;
}

if(query.equals("menu")){
System.out.println("\n🤖 Bot: Here are topics I can help with:");
System.out.println("----------------------------------------");
System.out.println("1. HOW TO JOIN SCHEME");
System.out.println("2. GOLD RATE");
System.out.println("3. PAYMENT METHODS");
System.out.println("4. SCHEME TYPES");
System.out.println("5. PENALTY / LATE PAYMENT");
System.out.println("6. MATURITY / COMPLETION");
System.out.println("7. REFUND");
System.out.println("8. MAKING CHARGES");
System.out.println("9. CONTACT SUPPORT");
System.out.println("10. OFFERS / DISCOUNTS");
System.out.println("11. CREDIT SCORE & POINTS");
System.out.println("12. GIFTS REDEMPTION");
System.out.println("----------------------------------------");
System.out.println("Type the number (1-12) or type your question!");
continue;
}

boolean matched = false;

switch(query) {
case "1":
case "how to join":
case "how to join scheme":
case "join scheme":
System.out.println("🤖 Bot: To join a scheme:\n" +
"1. Login as Customer\n" +
"2. View Available Schemes\n" +
"3. Click 'Join Gold Chit Scheme'\n" +
"4. Enter your details and scheme information\n" +
"5. Start paying installments");
matched = true;
break;

case "2":
case "gold rate":
case "rate":
case "gold price":
System.out.println("🤖 Bot: Current Gold Rate: ₹" + SchemeStorage.goldRatePerGram + " per gram.\n" +
"You can view gold rate history in Account Officer menu.\n" +
"Note: Gold rates are updated daily by Account Officer.");
matched = true;
break;

case "3":
case "payment methods":
case "how to pay":
case "payment":
System.out.println("🤖 Bot: We accept the following payment methods:\n" +
"• Cash (at branch)\n" +
"• Card (Debit/Credit)\n" +
"• UPI (Google Pay, PhonePe, etc.)\n" +
"• Net Banking\n" +
"• Online Payment Gateways\n\n" +
"Choose any method that's convenient for you!");
matched = true;
break;

case "4":
case "scheme types":
case "types":
case "scheme":
System.out.println("🤖 Bot: We offer two scheme types:\n\n" +
"📌 FIXED SCHEME:\n" +
"   • Fixed monthly installment amount\n" +
"   • Predictable payments\n" +
"   • Best for salaried individuals\n\n" +
"📌 FLEXIBLE SCHEME:\n" +
"   • Pay any amount between min and max limits\n" +
"   • Flexibility for variable income\n" +
"   • Best for business people");
matched = true;
break;

case "5":
case "penalty":
case "late payment":
case "late fee":
System.out.println("🤖 Bot: Late Payment Penalty:\n" +
"• Penalty = Late Days × Penalty Rate per Day\n" +
"• Penalty rate is set by Account Officer\n" +
"• Try to pay on time to avoid penalties\n" +
"• Contact Account Officer for exact calculation\n\n" +
"💡 Credit Points Impact:\n" +
"• Pay before 5th: +50 points\n" +
"• Pay 1st-10th: +25 points\n" +
"• Pay 11th-15th: +10 points\n" +
"• Pay 16th-20th: +5 points\n" +
"• Pay 21st-25th: 0 points\n" +
"• Pay after 25th: -10 points\n" +
"• Points can ONLY be redeemed for GIFTS!");
matched = true;
break;

case "6":
case "maturity":
case "completion":
case "scheme completion":
System.out.println("🤖 Bot: After completing all installments:\n" +
"✅ Scheme status becomes 'Completed'\n" +
"✅ You receive notification\n" +
"✅ You can purchase gold using your total paid amount\n" +
"✅ Visit 'Purchase Gold After Maturity' option\n\n" +
"Your total paid amount will be used to buy gold at current rates!");
matched = true;
break;

case "7":
case "refund":
case "withdrawal":
System.out.println("🤖 Bot: Refund Process:\n" +
"• Refunds are processed by Account Officer\n" +
"• Deductions may apply based on scheme terms\n" +
"• Processing time: 7-10 business days\n" +
"• Refund is credited to your registered bank account\n\n" +
"Contact Account Officer for refund requests.");
matched = true;
break;

case "8":
case "making charges":
case "making charge":
System.out.println("🤖 Bot: Current Making Charge: " + SchemeStorage.makingChargePercentage + "% of gold value.\n" +
"What are Making Charges?\n" +
"• Charges for crafting gold into jewelry\n" +
"• Percentage of total gold value\n" +
"• Can be updated by Admin\n" +
"• Special offers may waive making charges!");
matched = true;
break;

case "9":
case "contact":
case "support":
case "help":
System.out.println("🤖 Bot: Customer Support:\n" +
"📧 Email: support@goldmanagement.com\n" +
"📞 Phone: 1800-XXX-XXXX (Toll Free)\n" +
"🕒 Hours: Monday-Saturday, 10 AM - 6 PM\n" +
"📍 Visit your nearest branch for assistance\n\n" +
"We're here to help you!");
matched = true;
break;

case "10":
case "offer":
case "offers":
case "discount":
case "special offer":
System.out.println("🤖 Bot: Current Special Offers:\n" +
"Check 'View Special Offers' option in the main menu!\n\n" +
"Common offers include:\n" +
"🎉 Festival Bonus Discounts\n" +
"🎉 No Making Charges\n" +
"🎉 Early Bird Discounts\n\n" +
"New offers are added regularly by Admin!");
matched = true;
break;

case "11":
case "credit score":
case "credit points":
case "points":
System.out.println("🤖 Bot: Credit Score & Points System:\n" +
"• Credit Score ranges from 300-900\n" +
"• Higher score = Better benefits\n" +
"• Credit Points are earned for timely payments\n" +
"• Payment Timeline & Points:\n" +
"  - Before 5th: +50 points (EXCELLENT!)\n" +
"  - 1st-10th: +25 points (VERY GOOD!)\n" +
"  - 11th-15th: +10 points (Good!)\n" +
"  - 16th-20th: +5 points (OK)\n" +
"  - 21st-25th: 0 points (Late)\n" +
"  - After 25th: -10 points (Very Late)\n" +
"• Credit Points can ONLY be redeemed for GIFTS!\n" +
"• Check 'Redeem Credit Points for Gifts' in Customer Menu!");
matched = true;
break;

case "12":
case "gifts":
case "gift redemption":
case "redeem gifts":
System.out.println("🤖 Bot: Gift Redemption:\n" +
"• Use your credit points to redeem exciting gifts!\n" +
"• Check 'Redeem Credit Points for Gifts' in Customer Menu\n" +
"• Gifts include vouchers, discounts, silver coins, and more!\n" +
"• More points = Better gifts!\n" +
"• Make timely payments to earn more points!\n" +
"• Pay before 5th of month to earn 50 points!\n" +
"• Credit Points CANNOT be used for payment discounts!");
matched = true;
break;

default:
if(query.contains("join") || query.contains("register")){
System.out.println("🤖 Bot: To join a scheme:\n" +
"1. Register/Login as Customer\n" +
"2. View Available Schemes\n" +
"3. Click 'Join Gold Chit Scheme'\n" +
"Type '1' or 'how to join' for more details!");
matched = true;
}
else if(query.contains("gold") && (query.contains("rate") || query.contains("price"))){
System.out.println("🤖 Bot: Current Gold Rate: ₹" + SchemeStorage.goldRatePerGram + " per gram.\n" +
"Type '2' for more details on gold rates!");
matched = true;
}
else if(query.contains("pay")){
System.out.println("🤖 Bot: You can pay via Cash, Card, UPI, or Net Banking.\n" +
"Type '3' for complete payment methods information!");
matched = true;
}
else if(query.contains("scheme") && query.contains("type")){
System.out.println("🤖 Bot: We offer Fixed and Flexible schemes.\n" +
"Type '4' to learn about scheme types!");
matched = true;
}
else if(query.contains("late") || query.contains("penalty")){
System.out.println("🤖 Bot: Late payments attract daily penalties and reduce credit points.\n" +
"Type '5' for penalty calculation details!");
matched = true;
}
else if(query.contains("complete") || query.contains("mature")){
System.out.println("🤖 Bot: After completing all installments, you can purchase gold.\n" +
"Type '6' for maturity details!");
matched = true;
}
else if(query.contains("making") || query.contains("charge")){
System.out.println("🤖 Bot: Making charges are " + SchemeStorage.makingChargePercentage + "%.\n" +
"Type '8' for more details!");
matched = true;
}
else if(query.contains("credit") || query.contains("score") || query.contains("points")){
System.out.println("🤖 Bot: Check your credit score and points after each payment!\n" +
"Points can ONLY be redeemed for GIFTS!\n" +
"Type '11' for more information!");
matched = true;
}
else if(query.contains("gift") || query.contains("redeem")){
System.out.println("🤖 Bot: You can redeem credit points for gifts!\n" +
"Type '12' for gift redemption information!");
matched = true;
}
else {
System.out.println("🤖 Bot: I'm sorry, I didn't understand that.");
System.out.println("💡 Tip: Type 'menu' to see all topics I can help with!");
System.out.println("💡 You can also type numbers 1-12 for quick answers!");
}
break;
}
}
}
/* HELPER: CHECK APPLICABLE OFFERS */
double checkApplicableOffers(String schemeId, double amount){
LocalDate today = LocalDate.now();
double maxDiscount = 0;

for(int i=0; i<OfferStorage.offerId.size(); i++){
if(OfferStorage.offerStatus.get(i).equalsIgnoreCase("Active")){
try{
LocalDate from = LocalDate.parse(OfferStorage.validFrom.get(i), 
DateTimeFormatter.ofPattern("dd-MM-yyyy"));
LocalDate to = LocalDate.parse(OfferStorage.validTo.get(i), 
DateTimeFormatter.ofPattern("dd-MM-yyyy"));

if((today.isEqual(from) || today.isAfter(from)) && 
(today.isEqual(to) || today.isBefore(to))){

boolean applicable = false;
if(OfferStorage.applicableSchemes.get(i).equalsIgnoreCase("ALL")){
applicable = true;
} else {
String[] schemes = OfferStorage.applicableSchemes.get(i).split(",");
for(String s : schemes){
if(s.trim().equals(schemeId)){
applicable = true;
break;
}
}
}

if(applicable){
double discount = Double.parseDouble(OfferStorage.discountPercentage.get(i));
if(discount > maxDiscount){
maxDiscount = discount;
}
}
}
} catch(Exception e){
// Skip invalid dates
}
}
}

return maxDiscount;
}
}
/* ================= MAIN LOGIN SYSTEM ================= */
public class GoldChitSystem {
public static void main(String[] args) {
// Load all data from files at startup
DataManager.loadAllData();

Scanner sc = new Scanner(System.in);
int roleChoice=-1;
do{
System.out.println("\n===== ONLINE GOLD MANAGEMENT SYSTEM =====");
System.out.println("1. Admin");
System.out.println("2. Account Officer");
System.out.println("3. Customer");
System.out.println("0. Exit");
System.out.print("Enter Role Choice: ");
try {
roleChoice=sc.nextInt();
} catch(InputMismatchException e) {
System.out.println("Invalid input! Please enter a number.");
sc.nextLine();
continue;
}
sc.nextLine();
if(roleChoice==0){
System.out.println("Program Closed");
// Save all data before exiting
DataManager.saveAllData();
break;
}
if(roleChoice == 3) {
CustomerModule cm = new CustomerModule();
cm.customerAccess();
} else {
System.out.print("Enter Username: ");
String username=sc.nextLine();
System.out.print("Enter Password: ");
String password=sc.nextLine();
switch(roleChoice){
case 1:
if(username.equals("admin") && password.equals("admin123")){
System.out.println("Admin Login Successful");
AdminModule a=new AdminModule();
a.adminMenu();
}
else{
System.out.println("Invalid Admin Credentials");
}
break;
case 2:
if(username.equals("officer") && password.equals("officer123")){
System.out.println("Account Officer Login Successful");
AccountOfficer ao=new AccountOfficer();
ao.officerMenu();
}
else{
System.out.println("Invalid Officer Credentials");
}
break;
default:
System.out.println("Invalid Role Selection");
}
}
}while(roleChoice!=0);
// Final save before exit
DataManager.saveAllData();
sc.close();
}
}