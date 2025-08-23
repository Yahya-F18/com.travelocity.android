package p282h8;

import androidx.annotation.NonNull;
import java.util.HashSet;
import java.util.Set;

/* compiled from: StartupApiFeature.java */
/* renamed from: h8.j */
/* loaded from: classes12.dex */
public abstract class AbstractC31507j {

    /* renamed from: c */
    public static final Set<AbstractC31507j> f118093c = new HashSet();

    /* renamed from: a */
    public final String f118094a;

    /* renamed from: b */
    public final String f118095b;

    /* compiled from: StartupApiFeature.java */
    /* renamed from: h8.j$a */
    public static class a extends AbstractC31507j {
        public a(@NonNull String str, @NonNull String str2) {
            super(str, str2);
        }
    }

    /* compiled from: StartupApiFeature.java */
    /* renamed from: h8.j$b */
    public static class b extends AbstractC31507j {
        public b(@NonNull String str, @NonNull String str2) {
            super(str, str2);
        }
    }

    public AbstractC31507j(@NonNull String str, @NonNull String str2) {
        this.f118094a = str;
        this.f118095b = str2;
        f118093c.add(this);
    }
}
