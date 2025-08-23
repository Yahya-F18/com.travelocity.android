package z03;

import android.content.SharedPreferences;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import i03.C33465c;
import i03.C33466d;
import i03.EnumC33468f;
import i03.InterfaceC33467e;
import java.util.concurrent.Semaphore;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: SecureStorageRepository.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00112\u00020\u0001:\u0001\u0012B\u0013\b\u0007\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0011\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0010R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R$\u0010\u0019\u001a\u0004\u0018\u00010\u00148\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0012\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001b¨\u0006\u001d"}, m122960d2 = {"Lz03/b;", "Lz03/a;", "Landroid/content/SharedPreferences;", "sharedPreferences", "<init>", "(Landroid/content/SharedPreferences;)V", "Lt03/w;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lt03/w;", "userSession", "", "notifyClient", "", "e", "(Lt03/w;Z)V", "b", "()V", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroid/content/SharedPreferences;", "Li03/e;", "Li03/e;", PhoneLaunchActivity.TAG, "()Li03/e;", "(Li03/e;)V", "storageEmitter", "Ljava/util/concurrent/Semaphore;", "Ljava/util/concurrent/Semaphore;", "semaphore", "universal-login_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: z03.b */
/* loaded from: classes3.dex */
public final class C86437b implements InterfaceC86436a {

    /* renamed from: e */
    public static final int f356720e = 8;

    /* renamed from: a, reason: from kotlin metadata */
    public final SharedPreferences sharedPreferences;

    /* renamed from: b, reason: from kotlin metadata */
    public InterfaceC33467e storageEmitter;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Semaphore semaphore = new Semaphore(1);

    public C86437b(SharedPreferences sharedPreferences) {
        this.sharedPreferences = sharedPreferences;
    }

    @Override // z03.InterfaceC86436a
    /* renamed from: a */
    public void mo271219a(InterfaceC33467e interfaceC33467e) {
        this.storageEmitter = interfaceC33467e;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0038  */
    @Override // z03.InterfaceC86436a
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void mo271220b() throws java.lang.InterruptedException {
        /*
            r2 = this;
            java.util.concurrent.Semaphore r0 = r2.semaphore
            r0.acquire()
            android.content.SharedPreferences r0 = r2.sharedPreferences
            if (r0 == 0) goto L38
            android.content.SharedPreferences$Editor r0 = r0.edit()
            java.lang.String r1 = "user-session"
            android.content.SharedPreferences$Editor r0 = r0.remove(r1)
            boolean r0 = r0.commit()
            r1 = 0
            if (r0 == 0) goto L29
            i03.e r0 = r2.getStorageEmitter()
            if (r0 == 0) goto L36
            i03.a r1 = i03.C33463a.f126326d
            r0.mo69937c(r1)
            kotlin.Unit r1 = kotlin.Unit.f159932a
            goto L36
        L29:
            i03.e r0 = r2.getStorageEmitter()
            if (r0 == 0) goto L36
            i03.f r1 = i03.EnumC33468f.f126333f
            r0.mo69937c(r1)
            kotlin.Unit r1 = kotlin.Unit.f159932a
        L36:
            if (r1 != 0) goto L45
        L38:
            i03.e r0 = r2.getStorageEmitter()
            if (r0 == 0) goto L45
            i03.f r1 = i03.EnumC33468f.f126334g
            r0.mo69937c(r1)
            kotlin.Unit r0 = kotlin.Unit.f159932a
        L45:
            java.util.concurrent.Semaphore r2 = r2.semaphore
            r2.release()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: z03.C86437b.mo271220b():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    @Override // z03.InterfaceC86436a
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public t03.ULUserSession mo271221c() throws org.json.JSONException, java.lang.InterruptedException {
        /*
            r3 = this;
            java.util.concurrent.Semaphore r0 = r3.semaphore
            r0.acquire()
            android.content.SharedPreferences r0 = r3.sharedPreferences
            r1 = 0
            if (r0 == 0) goto L22
            java.lang.String r2 = "user-session"
            java.lang.String r0 = r0.getString(r2, r1)
            if (r0 == 0) goto L1c
            kotlin.jvm.internal.Intrinsics.m123812g(r0)
            t03.w r0 = r03.C63535h.m197860a(r0)
            if (r0 != 0) goto L1d
        L1c:
            r0 = r1
        L1d:
            if (r0 != 0) goto L20
            goto L22
        L20:
            r1 = r0
            goto L2d
        L22:
            i03.e r0 = r3.getStorageEmitter()
            if (r0 == 0) goto L2d
            i03.f r2 = i03.EnumC33468f.f126334g
            r0.mo69937c(r2)
        L2d:
            java.util.concurrent.Semaphore r3 = r3.semaphore
            r3.release()
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: z03.C86437b.mo271221c():t03.w");
    }

    @Override // z03.InterfaceC86436a
    /* renamed from: d */
    public void mo271222d() {
        SharedPreferences sharedPreferences = this.sharedPreferences;
        if (sharedPreferences != null) {
            Unit unit = null;
            String string = sharedPreferences.getString("user-session", null);
            if (string == null || string.length() == 0) {
                InterfaceC33467e storageEmitter = getStorageEmitter();
                if (storageEmitter != null) {
                    storageEmitter.mo69937c(C33466d.f126331d);
                    unit = Unit.f159932a;
                }
            } else {
                InterfaceC33467e storageEmitter2 = getStorageEmitter();
                if (storageEmitter2 != null) {
                    storageEmitter2.mo69937c(C33465c.f126330d);
                    unit = Unit.f159932a;
                }
            }
            if (unit != null) {
                return;
            }
        }
        InterfaceC33467e storageEmitter3 = getStorageEmitter();
        if (storageEmitter3 != null) {
            storageEmitter3.mo69937c(EnumC33468f.f126334g);
            Unit unit2 = Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x005b  */
    @Override // z03.InterfaceC86436a
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void mo271223e(@org.jetbrains.annotations.NotNull t03.ULUserSession r4, boolean r5) throws java.lang.InterruptedException {
        /*
            r3 = this;
            java.lang.String r0 = "userSession"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.util.concurrent.Semaphore r0 = r3.semaphore
            r0.acquire()
            android.content.SharedPreferences r0 = r3.sharedPreferences
            if (r0 == 0) goto L5b
            android.content.SharedPreferences$Editor r0 = r0.edit()
            java.lang.String r1 = "user-session"
            java.lang.String r2 = r03.C63535h.m197868i(r4)
            android.content.SharedPreferences$Editor r0 = r0.putString(r1, r2)
            boolean r0 = r0.commit()
            r1 = 0
            if (r0 == 0) goto L3c
            i03.b r0 = i03.C33464b.f126327d
            t03.d r4 = r4.getSuccessType()
            r0.m99206b(r4)
            if (r5 == 0) goto L39
            i03.e r4 = r3.getStorageEmitter()
            if (r4 == 0) goto L59
            r4.mo69937c(r0)
        L39:
            kotlin.Unit r1 = kotlin.Unit.f159932a
            goto L59
        L3c:
            if (r5 == 0) goto L4c
            i03.e r4 = r3.getStorageEmitter()
            if (r4 == 0) goto L59
            i03.f r5 = i03.EnumC33468f.f126332e
            r4.mo69937c(r5)
            kotlin.Unit r1 = kotlin.Unit.f159932a
            goto L59
        L4c:
            i03.e r4 = r3.getStorageEmitter()
            if (r4 == 0) goto L59
            i03.f r5 = i03.EnumC33468f.f126332e
            r4.mo69935a(r5)
            kotlin.Unit r1 = kotlin.Unit.f159932a
        L59:
            if (r1 != 0) goto L68
        L5b:
            i03.e r4 = r3.getStorageEmitter()
            if (r4 == 0) goto L68
            i03.f r5 = i03.EnumC33468f.f126334g
            r4.mo69937c(r5)
            kotlin.Unit r4 = kotlin.Unit.f159932a
        L68:
            java.util.concurrent.Semaphore r3 = r3.semaphore
            r3.release()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: z03.C86437b.mo271223e(t03.w, boolean):void");
    }

    /* renamed from: f, reason: from getter */
    public InterfaceC33467e getStorageEmitter() {
        return this.storageEmitter;
    }
}
