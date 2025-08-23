package com.google.accompanist.flowlayout;

import androidx.compose.foundation.layout.C2008g;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: Flow.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, m122960d2 = {"Lcom/google/accompanist/flowlayout/c;", "", "Landroidx/compose/foundation/layout/g$m;", "arrangement", "<init>", "(Ljava/lang/String;ILandroidx/compose/foundation/layout/g$m;)V", "d", "Landroidx/compose/foundation/layout/g$m;", "b", "()Landroidx/compose/foundation/layout/g$m;", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "flowlayout_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: com.google.accompanist.flowlayout.c */
/* loaded from: classes10.dex */
public final class EnumC18766c {

    /* renamed from: e */
    public static final EnumC18766c f61134e;

    /* renamed from: f */
    public static final EnumC18766c f61135f;

    /* renamed from: g */
    public static final EnumC18766c f61136g;

    /* renamed from: h */
    public static final EnumC18766c f61137h;

    /* renamed from: i */
    public static final EnumC18766c f61138i;

    /* renamed from: j */
    public static final EnumC18766c f61139j;

    /* renamed from: k */
    public static final /* synthetic */ EnumC18766c[] f61140k;

    /* renamed from: l */
    public static final /* synthetic */ EnumEntries f61141l;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C2008g.m arrangement;

    static {
        C2008g c2008g = C2008g.f10113a;
        f61134e = new EnumC18766c("Center", 0, c2008g.m7421b());
        f61135f = new EnumC18766c("Start", 1, c2008g.m7427h());
        f61136g = new EnumC18766c("End", 2, c2008g.m7420a());
        f61137h = new EnumC18766c("SpaceEvenly", 3, c2008g.m7425f());
        f61138i = new EnumC18766c("SpaceBetween", 4, c2008g.m7424e());
        f61139j = new EnumC18766c("SpaceAround", 5, c2008g.m7423d());
        EnumC18766c[] enumC18766cArrM49517a = m49517a();
        f61140k = enumC18766cArrM49517a;
        f61141l = EnumEntriesKt.m123683a(enumC18766cArrM49517a);
    }

    public EnumC18766c(String str, int i14, C2008g.m mVar) {
        this.arrangement = mVar;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC18766c[] m49517a() {
        return new EnumC18766c[]{f61134e, f61135f, f61136g, f61137h, f61138i, f61139j};
    }

    public static EnumC18766c valueOf(String str) {
        return (EnumC18766c) Enum.valueOf(EnumC18766c.class, str);
    }

    public static EnumC18766c[] values() {
        return (EnumC18766c[]) f61140k.clone();
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final C2008g.m getArrangement() {
        return this.arrangement;
    }
}
