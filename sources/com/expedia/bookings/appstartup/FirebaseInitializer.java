package com.expedia.bookings.appstartup;

import android.content.Context;
import com.google.firebase.FirebaseApp;
import java.util.List;
import jn3.C37337h;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p039b8.InterfaceC6142a;

/* compiled from: FirebaseInitializer.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00010\n0\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lcom/expedia/bookings/appstartup/FirebaseInitializer;", "Lb8/a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "create", "(Landroid/content/Context;)V", "", "Ljava/lang/Class;", "dependencies", "()Ljava/util/List;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class FirebaseInitializer implements InterfaceC6142a<Unit> {
    public static final int $stable = 0;

    @Override // p039b8.InterfaceC6142a
    public /* bridge */ /* synthetic */ Unit create(Context context) {
        create2(context);
        return Unit.f159932a;
    }

    @Override // p039b8.InterfaceC6142a
    @NotNull
    public List<Class<? extends InterfaceC6142a<?>>> dependencies() {
        return C41063f.m123527n();
    }

    /* renamed from: create, reason: avoid collision after fix types in other method */
    public void create2(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        FirebaseApp.m53248r(context);
        C37337h.m111590b().m111594f(true);
    }
}
