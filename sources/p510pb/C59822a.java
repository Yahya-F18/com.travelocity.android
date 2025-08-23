package p510pb;

import android.content.Context;
import com.google.android.play.core.integrity.IntegrityManagerFactory;
import com.google.android.play.core.integrity.StandardIntegrityManager;
import kotlin.jvm.internal.Intrinsics;
import p316ib.C33980f;
import p570rb.InterfaceC63922a;
import xv3.AbstractC84087k0;

/* renamed from: pb.a */
/* loaded from: classes12.dex */
public final class C59822a {

    /* renamed from: a */
    public final AbstractC84087k0 f237796a;

    /* renamed from: b */
    public final InterfaceC63922a f237797b;

    /* renamed from: c */
    public final StandardIntegrityManager f237798c;

    /* renamed from: d */
    public final Long f237799d;

    public C59822a(Context context, AbstractC84087k0 dispatcher, InterfaceC63922a micsRepo) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        Intrinsics.checkNotNullParameter(micsRepo, "micsRepo");
        this.f237796a = dispatcher;
        this.f237797b = micsRepo;
        StandardIntegrityManager standardIntegrityManagerCreateStandard = IntegrityManagerFactory.createStandard(context);
        Intrinsics.checkNotNullExpressionValue(standardIntegrityManagerCreateStandard, "createStandard(...)");
        this.f237798c = standardIntegrityManagerCreateStandard;
        this.f237799d = C33980f.f128914a;
    }
}
