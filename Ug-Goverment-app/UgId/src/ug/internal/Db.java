package ug.internal;

public class Db {

        public static boolean isValid(String nin) {
            return nin != null && nin.startsWith("UG");
        }
    }

