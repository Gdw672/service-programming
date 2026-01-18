package edu.rutmiit.demo.cosmosapicontract.exception;

public class MissionCodeAlreadyExistsException extends RuntimeException {
    public MissionCodeAlreadyExistsException(String code) {
        super("Mission with code=" + code + " already exists");
    }
}