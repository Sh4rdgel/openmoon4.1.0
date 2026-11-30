package com.moon.client.render;

import java.util.ArrayList;
import java.util.List;

public class MoonClass_ra {
    public final List<NameRecord_rc> definitions = new ArrayList<>();
    public boolean definingType;
    public boolean definingArray;
    public boolean structArrayDefinition;
    public boolean definingStruct;
    public boolean definingStructType;
    public boolean parsingString;
    public NameRecord_rc typeDefinition;
    public FlowRecord_rd arrayAssign;
    public NameRecord_rf structAssign;
    public String currentDefinition = "";
    public String assignName;
}
