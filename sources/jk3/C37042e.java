package jk3;

import android.app.Activity;
import android.content.Context;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import jk3.InterfaceC37046i;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p224f.AbstractC26144b;

/* compiled from: MutablePermissionState.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0000¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0014R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0015R+\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u000e8V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\r\u0010\u0017\u001a\u0004\b\u0018\u0010\u0010\"\u0004\b\u0019\u0010\u001aR*\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u001c8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b\u001d\u0010!¨\u0006#"}, m122960d2 = {"Ljk3/e;", "Ljk3/g;", "", "permission", "Landroid/content/Context;", "context", "Landroid/app/Activity;", "activity", "<init>", "(Ljava/lang/String;Landroid/content/Context;Landroid/app/Activity;)V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()V", "d", "Ljk3/i;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljk3/i;", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "Landroid/content/Context;", "Landroid/app/Activity;", "<set-?>", "Ln0/i1;", "getStatus", PhoneLaunchActivity.TAG, "(Ljk3/i;)V", "status", "Lf/b;", "e", "Lf/b;", "getLauncher$permissions_release", "()Lf/b;", "(Lf/b;)V", "launcher", "permissions_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: jk3.e */
/* loaded from: classes10.dex */
public final class C37042e implements InterfaceC37044g {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String permission;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Activity activity;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 status;

    /* renamed from: e, reason: from kotlin metadata */
    public AbstractC26144b<String> launcher;

    public C37042e(@NotNull String permission, @NotNull Context context, @NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(permission, "permission");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.permission = permission;
        this.context = context;
        this.activity = activity;
        this.status = C53513x2.m167685f(m110669c(), null, 2, null);
    }

    @Override // jk3.InterfaceC37044g
    /* renamed from: a */
    public void mo110667a() {
        Unit unit;
        AbstractC26144b<String> abstractC26144b = this.launcher;
        if (abstractC26144b != null) {
            abstractC26144b.m77483a(getPermission());
            unit = Unit.f159932a;
        } else {
            unit = null;
        }
        if (unit == null) {
            throw new IllegalStateException("ActivityResultLauncher cannot be null");
        }
    }

    @Override // jk3.InterfaceC37044g
    @NotNull
    /* renamed from: b, reason: from getter */
    public String getPermission() {
        return this.permission;
    }

    /* renamed from: c */
    public final InterfaceC37046i m110669c() {
        return C37047j.m110682c(this.context, getPermission()) ? InterfaceC37046i.b.f142132a : new InterfaceC37046i.Denied(C37047j.m110686g(this.activity, getPermission()));
    }

    /* renamed from: d */
    public final void m110670d() {
        m110672f(m110669c());
    }

    /* renamed from: e */
    public final void m110671e(AbstractC26144b<String> abstractC26144b) {
        this.launcher = abstractC26144b;
    }

    /* renamed from: f */
    public void m110672f(@NotNull InterfaceC37046i interfaceC37046i) {
        Intrinsics.checkNotNullParameter(interfaceC37046i, "<set-?>");
        this.status.setValue(interfaceC37046i);
    }

    @Override // jk3.InterfaceC37044g
    @NotNull
    public InterfaceC37046i getStatus() {
        return (InterfaceC37046i) this.status.getValue();
    }
}
