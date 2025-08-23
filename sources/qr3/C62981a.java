package qr3;

import android.content.Context;
import java.util.Set;
import or3.C58288d;
import xr3.C83895d;

/* compiled from: FragmentGetContextFix.java */
/* renamed from: qr3.a */
/* loaded from: classes11.dex */
public final class C62981a {

    /* compiled from: FragmentGetContextFix.java */
    /* renamed from: qr3.a$a */
    public interface a {
        Set<Boolean> getDisableFragmentGetContextFix();
    }

    /* renamed from: a */
    public static boolean m196017a(Context context) {
        Set<Boolean> disableFragmentGetContextFix = ((a) C58288d.m182404a(context, a.class)).getDisableFragmentGetContextFix();
        C83895d.m264097d(disableFragmentGetContextFix.size() <= 1, "Cannot bind the flag @DisableFragmentGetContextFix more than once.", new Object[0]);
        if (disableFragmentGetContextFix.isEmpty()) {
            return true;
        }
        return disableFragmentGetContextFix.iterator().next().booleanValue();
    }
}
