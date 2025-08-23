package androidx.work;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.view.AbstractC4088e0;
import com.google.common.util.concurrent.InterfaceFutureC19207o;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import p567r8.C63848p0;

/* compiled from: WorkManager.java */
@SuppressLint({"AddedAbstractMethod"})
/* renamed from: androidx.work.h0 */
/* loaded from: classes12.dex */
public abstract class AbstractC4905h0 {

    /* compiled from: WorkManager.java */
    /* renamed from: androidx.work.h0$a */
    public enum a {
        NOT_APPLIED,
        APPLIED_IMMEDIATELY,
        APPLIED_FOR_NEXT_RUN
    }

    @NonNull
    /* renamed from: j */
    public static AbstractC4905h0 m23405j(@NonNull Context context) {
        return C63848p0.m198601t(context);
    }

    /* renamed from: m */
    public static void m23406m(@NonNull Context context, @NonNull C4894c c4894c) {
        C63848p0.m198598m(context, c4894c);
    }

    /* renamed from: n */
    public static boolean m23407n() {
        return C63848p0.m198599n();
    }

    @NonNull
    /* renamed from: a */
    public final AbstractC4901f0 m23408a(@NonNull String str, @NonNull EnumC4943k enumC4943k, @NonNull C4960y c4960y) {
        return mo23409b(str, enumC4943k, Collections.singletonList(c4960y));
    }

    @NonNull
    /* renamed from: b */
    public abstract AbstractC4901f0 mo23409b(@NonNull String str, @NonNull EnumC4943k enumC4943k, @NonNull List<C4960y> list);

    @NonNull
    /* renamed from: c */
    public abstract InterfaceC4961z mo23410c(@NonNull String str);

    @NonNull
    /* renamed from: d */
    public abstract InterfaceC4961z mo23411d(@NonNull String str);

    @NonNull
    /* renamed from: e */
    public final InterfaceC4961z m23412e(@NonNull AbstractC4907i0 abstractC4907i0) {
        return mo23413f(Collections.singletonList(abstractC4907i0));
    }

    @NonNull
    /* renamed from: f */
    public abstract InterfaceC4961z mo23413f(@NonNull List<? extends AbstractC4907i0> list);

    @NonNull
    /* renamed from: g */
    public abstract InterfaceC4961z mo23414g(@NonNull String str, @NonNull EnumC4941j enumC4941j, @NonNull C4893b0 c4893b0);

    @NonNull
    /* renamed from: h */
    public InterfaceC4961z m23415h(@NonNull String str, @NonNull EnumC4943k enumC4943k, @NonNull C4960y c4960y) {
        return mo23416i(str, enumC4943k, Collections.singletonList(c4960y));
    }

    @NonNull
    /* renamed from: i */
    public abstract InterfaceC4961z mo23416i(@NonNull String str, @NonNull EnumC4943k enumC4943k, @NonNull List<C4960y> list);

    @NonNull
    /* renamed from: k */
    public abstract AbstractC4088e0<C4903g0> mo23417k(@NonNull UUID uuid);

    @NonNull
    /* renamed from: l */
    public abstract InterfaceFutureC19207o<List<C4903g0>> mo23418l(@NonNull String str);
}
