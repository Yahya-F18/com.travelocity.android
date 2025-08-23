package com.expedia.bookings.enums;

import com.expedia.bookings.enums.TemplateBrandID;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import nw3.InterfaceC56343d;
import nw3.InterfaceC56355p;
import org.jetbrains.annotations.NotNull;
import rw3.C66234j0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: TemplateBrandID.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0087\u0081\u0002\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u0013\b\u0002\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\r"}, m122960d2 = {"Lcom/expedia/bookings/enums/TemplateBrandID;", "", "id", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getId", "()Ljava/lang/String;", "TEMPLATE_BRAND_ID_EXPEDIA", "TEMPLATE_BRAND_ID_HCOM", "TEMPLATE_BRAND_ID_VRBO", "TEMPLATE_BRAND_ID_COMET", "Companion", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes4.dex */
public final class TemplateBrandID {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TemplateBrandID[] $VALUES;

    @NotNull
    private static final Lazy<InterfaceC56343d<Object>> $cachedSerializer$delegate;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;
    private final String id;
    public static final TemplateBrandID TEMPLATE_BRAND_ID_EXPEDIA = new TemplateBrandID("TEMPLATE_BRAND_ID_EXPEDIA", 0, "home/expedia-android");
    public static final TemplateBrandID TEMPLATE_BRAND_ID_HCOM = new TemplateBrandID("TEMPLATE_BRAND_ID_HCOM", 1, "home/hotels-android");
    public static final TemplateBrandID TEMPLATE_BRAND_ID_VRBO = new TemplateBrandID("TEMPLATE_BRAND_ID_VRBO", 2, "home/vrbo-android");
    public static final TemplateBrandID TEMPLATE_BRAND_ID_COMET = new TemplateBrandID("TEMPLATE_BRAND_ID_COMET", 3, "home/comet-android");

    /* compiled from: TemplateBrandID.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/enums/TemplateBrandID$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/enums/TemplateBrandID;", "serializer", "()Lnw3/d;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        private final /* synthetic */ InterfaceC56343d get$cachedSerializer() {
            return (InterfaceC56343d) TemplateBrandID.$cachedSerializer$delegate.getValue();
        }

        @NotNull
        public final InterfaceC56343d<TemplateBrandID> serializer() {
            return get$cachedSerializer();
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static final /* synthetic */ TemplateBrandID[] $values() {
        return new TemplateBrandID[]{TEMPLATE_BRAND_ID_EXPEDIA, TEMPLATE_BRAND_ID_HCOM, TEMPLATE_BRAND_ID_VRBO, TEMPLATE_BRAND_ID_COMET};
    }

    static {
        TemplateBrandID[] templateBrandIDArr$values = $values();
        $VALUES = templateBrandIDArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(templateBrandIDArr$values);
        INSTANCE = new Companion(null);
        $cachedSerializer$delegate = LazyKt__LazyJVMKt.m122955a(LazyThreadSafetyMode.f159890e, new Function0() { // from class: l63.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TemplateBrandID._init_$_anonymous_();
            }
        });
    }

    private TemplateBrandID(String str, int i14, String str2) {
        this.id = str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ InterfaceC56343d _init_$_anonymous_() {
        return C66234j0.m207739b("com.expedia.bookings.enums.TemplateBrandID", values());
    }

    @NotNull
    public static EnumEntries<TemplateBrandID> getEntries() {
        return $ENTRIES;
    }

    public static TemplateBrandID valueOf(String str) {
        return (TemplateBrandID) Enum.valueOf(TemplateBrandID.class, str);
    }

    public static TemplateBrandID[] values() {
        return (TemplateBrandID[]) $VALUES.clone();
    }

    public final String getId() {
        return this.id;
    }
}
