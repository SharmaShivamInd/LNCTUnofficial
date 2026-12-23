package org.sharma.lnct.model;

import java.util.List;

public record Subject(String code,
        String name,
        String folder,
        String thumbfolder,
        List<Paper> papers) {}
