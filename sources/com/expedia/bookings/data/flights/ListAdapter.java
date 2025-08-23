package com.expedia.bookings.data.flights;

import com.google.gson.AbstractC19444v;
import com.google.gson.C19427e;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import up3.C76131a;
import up3.C76133c;
import up3.EnumC76132b;

/* compiled from: ListAdapter.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000*\u0004\b\u0000\u0010\u00012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00030\u0002B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\n\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00032\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\f2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/bookings/data/flights/ListAdapter;", "T", "Lcom/google/gson/v;", "", "Ljava/lang/Class;", "clazz", "<init>", "(Ljava/lang/Class;)V", "Lup3/a;", "reader", "read", "(Lup3/a;)Ljava/util/List;", "Lup3/c;", "writer", "value", "", "write", "(Lup3/c;Ljava/util/List;)V", "Ljava/lang/Class;", "Lcom/google/gson/e;", "gson", "Lcom/google/gson/e;", "getGson", "()Lcom/google/gson/e;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class ListAdapter<T> extends AbstractC19444v<List<? extends T>> {

    @NotNull
    private final Class<T> clazz;

    @NotNull
    private final C19427e gson;

    /* compiled from: ListAdapter.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[EnumC76132b.values().length];
            try {
                iArr[EnumC76132b.BOOLEAN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC76132b.BEGIN_OBJECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC76132b.BEGIN_ARRAY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public ListAdapter(@NotNull Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        this.clazz = clazz;
        this.gson = new C19427e();
    }

    @NotNull
    public final C19427e getGson() {
        return this.gson;
    }

    @Override // com.google.gson.AbstractC19444v
    public List<T> read(@NotNull C76131a reader) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        ArrayList arrayList = new ArrayList();
        EnumC76132b enumC76132bMo189855I = reader.mo189855I();
        int i14 = enumC76132bMo189855I == null ? -1 : WhenMappings.$EnumSwitchMapping$0[enumC76132bMo189855I.ordinal()];
        if (i14 == 1) {
            arrayList.add(this.gson.m53909o(reader, this.clazz));
            return arrayList;
        }
        if (i14 == 2) {
            arrayList.add(this.gson.m53909o(reader, this.clazz));
            return arrayList;
        }
        if (i14 == 3) {
            reader.mo189856a();
            while (reader.hasNext()) {
                arrayList.add(this.gson.m53909o(reader, this.clazz));
            }
            reader.mo189858f();
            return arrayList;
        }
        throw new IllegalStateException("Unexpected token " + reader.mo189855I() + " in response");
    }

    @Override // com.google.gson.AbstractC19444v
    public void write(@NotNull C76133c writer, List<? extends T> value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        throw new NotImplementedError("write() not defined");
    }
}
