package androidx.work;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.work.C4894c;
import java.util.Collections;
import java.util.List;
import p039b8.InterfaceC6142a;

/* loaded from: classes12.dex */
public final class WorkManagerInitializer implements InterfaceC6142a<AbstractC4905h0> {

    /* renamed from: a */
    public static final String f26781a = AbstractC4957v.m23600i("WrkMgrInitializer");

    @Override // p039b8.InterfaceC6142a
    @NonNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AbstractC4905h0 create(@NonNull Context context) {
        AbstractC4957v.m23598e().mo23601a(f26781a, "Initializing WorkManager with default configuration.");
        AbstractC4905h0.m23406m(context, new C4894c.a().m23346a());
        return AbstractC4905h0.m23405j(context);
    }

    @Override // p039b8.InterfaceC6142a
    @NonNull
    public List<Class<? extends InterfaceC6142a<?>>> dependencies() {
        return Collections.EMPTY_LIST;
    }
}
