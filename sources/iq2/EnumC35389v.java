package iq2;

import com.expedia.flights.results.oneKeyLoyalty.presentation.view.OneKeyLoyaltyFragment;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: LodgingScreenMode.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Liq2/v;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: iq2.v */
/* loaded from: classes2.dex */
public final class EnumC35389v {

    /* renamed from: d */
    public static final EnumC35389v f135191d = new EnumC35389v("SHOW_TYPEAHEAD_IF_EMPTY", 0);

    /* renamed from: e */
    public static final EnumC35389v f135192e = new EnumC35389v(OneKeyLoyaltyFragment.DEFAULT, 1);

    /* renamed from: f */
    public static final /* synthetic */ EnumC35389v[] f135193f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f135194g;

    static {
        EnumC35389v[] enumC35389vArrM105743a = m105743a();
        f135193f = enumC35389vArrM105743a;
        f135194g = EnumEntriesKt.m123683a(enumC35389vArrM105743a);
    }

    public EnumC35389v(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC35389v[] m105743a() {
        return new EnumC35389v[]{f135191d, f135192e};
    }

    public static EnumC35389v valueOf(String str) {
        return (EnumC35389v) Enum.valueOf(EnumC35389v.class, str);
    }

    public static EnumC35389v[] values() {
        return (EnumC35389v[]) f135193f.clone();
    }
}
