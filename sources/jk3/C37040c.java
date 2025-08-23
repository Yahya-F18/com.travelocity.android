package jk3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import jk3.InterfaceC37046i;
import kotlin.C53493s2;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p224f.AbstractC26144b;

/* compiled from: MutableMultiplePermissionsState.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ#\u0010\u000e\u001a\u00020\u00072\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nH\u0000¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0010R \u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00110\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0010\u001a\u0004\b\u0012\u0010\u0013R!\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00110\u00028VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0013R\u001b\u0010\u001b\u001a\u00020\f8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0019\u0010\u001aR\u001b\u0010\u001d\u001a\u00020\f8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u0016\u001a\u0004\b\u001c\u0010\u001aR0\u0010%\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u001f\u0018\u00010\u001e8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b\u0018\u0010$¨\u0006&"}, m122960d2 = {"Ljk3/c;", "Ljk3/a;", "", "Ljk3/e;", "mutablePermissions", "<init>", "(Ljava/util/List;)V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()V", "", "", "", "permissionsStatus", "e", "(Ljava/util/Map;)V", "Ljava/util/List;", "Ljk3/g;", "b", "()Ljava/util/List;", "permissions", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ln0/d3;", "revokedPermissions", "d", "getAllPermissionsGranted", "()Z", "allPermissionsGranted", "getShouldShowRationale", "shouldShowRationale", "Lf/b;", "", PhoneLaunchActivity.TAG, "Lf/b;", "getLauncher$permissions_release", "()Lf/b;", "(Lf/b;)V", "launcher", "permissions_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: jk3.c */
/* loaded from: classes10.dex */
public final class C37040c implements InterfaceC37038a {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final List<C37042e> mutablePermissions;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final List<InterfaceC37044g> permissions;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53426d3 revokedPermissions;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53426d3 allPermissionsGranted;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53426d3 shouldShowRationale;

    /* renamed from: f, reason: from kotlin metadata */
    public AbstractC26144b<String[]> launcher;

    /* compiled from: MutableMultiplePermissionsState.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: jk3.c$a */
    public static final class a extends Lambda implements Function0<Boolean> {
        public a() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Boolean invoke() {
            boolean z14;
            List<InterfaceC37044g> listMo110654b = C37040c.this.mo110654b();
            if ((listMo110654b instanceof Collection) && listMo110654b.isEmpty()) {
                z14 = true;
            } else {
                Iterator<T> it = listMo110654b.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (!C37047j.m110685f(((InterfaceC37044g) it.next()).getStatus())) {
                        if (C37040c.this.m110657c().isEmpty()) {
                            break;
                        }
                        z14 = false;
                    }
                }
            }
            return Boolean.valueOf(z14);
        }
    }

    /* compiled from: MutableMultiplePermissionsState.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"", "Ljk3/g;", "invoke", "()Ljava/util/List;", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: jk3.c$b */
    public static final class b extends Lambda implements Function0<List<? extends InterfaceC37044g>> {
        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final List<? extends InterfaceC37044g> invoke() {
            List<InterfaceC37044g> listMo110654b = C37040c.this.mo110654b();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listMo110654b) {
                if (!Intrinsics.m123810e(((InterfaceC37044g) obj).getStatus(), InterfaceC37046i.b.f142132a)) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        }
    }

    /* compiled from: MutableMultiplePermissionsState.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: jk3.c$c */
    public static final class c extends Lambda implements Function0<Boolean> {
        public c() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Boolean invoke() {
            List<InterfaceC37044g> listMo110654b = C37040c.this.mo110654b();
            boolean z14 = false;
            if (!(listMo110654b instanceof Collection) || !listMo110654b.isEmpty()) {
                Iterator<T> it = listMo110654b.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (C37047j.m110684e(((InterfaceC37044g) it.next()).getStatus())) {
                        z14 = true;
                        break;
                    }
                }
            }
            return Boolean.valueOf(z14);
        }
    }

    public C37040c(@NotNull List<C37042e> mutablePermissions) {
        Intrinsics.checkNotNullParameter(mutablePermissions, "mutablePermissions");
        this.mutablePermissions = mutablePermissions;
        this.permissions = mutablePermissions;
        this.revokedPermissions = C53493s2.m167617d(new b());
        this.allPermissionsGranted = C53493s2.m167617d(new a());
        this.shouldShowRationale = C53493s2.m167617d(new c());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jk3.InterfaceC37038a
    /* renamed from: a */
    public void mo110653a() {
        Unit unit;
        AbstractC26144b<String[]> abstractC26144b = this.launcher;
        if (abstractC26144b != 0) {
            List<InterfaceC37044g> listMo110654b = mo110654b();
            ArrayList arrayList = new ArrayList(C41064g.m123540y(listMo110654b, 10));
            Iterator<T> it = listMo110654b.iterator();
            while (it.hasNext()) {
                arrayList.add(((InterfaceC37044g) it.next()).getPermission());
            }
            abstractC26144b.m77483a(arrayList.toArray(new String[0]));
            unit = Unit.f159932a;
        } else {
            unit = null;
        }
        if (unit == null) {
            throw new IllegalStateException("ActivityResultLauncher cannot be null");
        }
    }

    @Override // jk3.InterfaceC37038a
    @NotNull
    /* renamed from: b */
    public List<InterfaceC37044g> mo110654b() {
        return this.permissions;
    }

    @NotNull
    /* renamed from: c */
    public List<InterfaceC37044g> m110657c() {
        return (List) this.revokedPermissions.getValue();
    }

    /* renamed from: d */
    public final void m110658d(AbstractC26144b<String[]> abstractC26144b) {
        this.launcher = abstractC26144b;
    }

    /* renamed from: e */
    public final void m110659e(@NotNull Map<String, Boolean> permissionsStatus) {
        Object next;
        Intrinsics.checkNotNullParameter(permissionsStatus, "permissionsStatus");
        for (String str : permissionsStatus.keySet()) {
            Iterator<T> it = this.mutablePermissions.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.m123810e(((C37042e) next).getPermission(), str)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C37042e c37042e = (C37042e) next;
            if (c37042e != null && permissionsStatus.get(str) != null) {
                c37042e.m110670d();
            }
        }
    }
}
