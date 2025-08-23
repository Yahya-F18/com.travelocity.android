package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: Modality.kt */
/* loaded from: classes11.dex */
public final class Modality {

    /* renamed from: d */
    @NotNull
    public static final Companion f161003d;

    /* renamed from: e */
    public static final Modality f161004e = new Modality("FINAL", 0);

    /* renamed from: f */
    public static final Modality f161005f = new Modality("SEALED", 1);

    /* renamed from: g */
    public static final Modality f161006g = new Modality("OPEN", 2);

    /* renamed from: h */
    public static final Modality f161007h = new Modality("ABSTRACT", 3);

    /* renamed from: i */
    public static final /* synthetic */ Modality[] f161008i;

    /* renamed from: j */
    public static final /* synthetic */ EnumEntries f161009j;

    /* compiled from: Modality.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final Modality m124911a(boolean z14, boolean z15, boolean z16) {
            return z14 ? Modality.f161005f : z15 ? Modality.f161007h : z16 ? Modality.f161006g : Modality.f161004e;
        }

        private Companion() {
        }
    }

    static {
        Modality[] modalityArrM124910a = m124910a();
        f161008i = modalityArrM124910a;
        f161009j = EnumEntriesKt.m123683a(modalityArrM124910a);
        f161003d = new Companion(null);
    }

    public Modality(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ Modality[] m124910a() {
        return new Modality[]{f161004e, f161005f, f161006g, f161007h};
    }

    public static Modality valueOf(String str) {
        return (Modality) Enum.valueOf(Modality.class, str);
    }

    public static Modality[] values() {
        return (Modality[]) f161008i.clone();
    }
}
