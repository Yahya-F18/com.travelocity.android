package com.google.accompanist.flowlayout;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: Layout.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lcom/google/accompanist/flowlayout/b;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "flowlayout_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: com.google.accompanist.flowlayout.b */
/* loaded from: classes10.dex */
public final class EnumC18765b {

    /* renamed from: d */
    public static final EnumC18765b f61130d = new EnumC18765b("Horizontal", 0);

    /* renamed from: e */
    public static final EnumC18765b f61131e = new EnumC18765b("Vertical", 1);

    /* renamed from: f */
    public static final /* synthetic */ EnumC18765b[] f61132f;

    /* renamed from: g */
    public static final /* synthetic */ EnumEntries f61133g;

    static {
        EnumC18765b[] enumC18765bArrM49516a = m49516a();
        f61132f = enumC18765bArrM49516a;
        f61133g = EnumEntriesKt.m123683a(enumC18765bArrM49516a);
    }

    public EnumC18765b(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC18765b[] m49516a() {
        return new EnumC18765b[]{f61130d, f61131e};
    }

    public static EnumC18765b valueOf(String str) {
        return (EnumC18765b) Enum.valueOf(EnumC18765b.class, str);
    }

    public static EnumC18765b[] values() {
        return (EnumC18765b[]) f61132f.clone();
    }
}
