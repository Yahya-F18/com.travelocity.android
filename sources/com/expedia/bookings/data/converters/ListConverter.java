package com.expedia.bookings.data.converters;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import rw3.C66213f;
import rw3.C66302x2;
import sw3.AbstractC70099b;

/* compiled from: ListConverter.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007H\u0007J\u001a\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0007¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/data/converters/ListConverter;", "", "<init>", "()V", "fromListOfStrings", "", "value", "", "toListOfStrings", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class ListConverter {
    public static final int $stable = 0;

    public final String fromListOfStrings(List<String> value) {
        if (value == null) {
            return null;
        }
        AbstractC70099b.Companion companion = AbstractC70099b.INSTANCE;
        companion.getSerializersModule();
        return companion.mo175549c(new C66213f(C66302x2.f265857a), value);
    }

    public final List<String> toListOfStrings(String value) {
        if (value == null) {
            return null;
        }
        AbstractC70099b.Companion companion = AbstractC70099b.INSTANCE;
        companion.getSerializersModule();
        return (List) companion.mo175548b(new C66213f(C66302x2.f265857a), value);
    }
}
