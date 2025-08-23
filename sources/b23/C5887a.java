package b23;

import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41077t;
import o03.IdentityCaptchaArkoseMobileAppWidgetAction;
import t03.C71320v;

/* compiled from: UIReporting.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"Lb23/a;", "Lt03/v;", "Lo03/s1;", "arkoseWidget", "<init>", "(Lo03/s1;)V", "ui_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: b23.a */
/* loaded from: classes3.dex */
public final class C5887a extends C71320v {
    public C5887a(IdentityCaptchaArkoseMobileAppWidgetAction identityCaptchaArkoseMobileAppWidgetAction) {
        super("UI-ArkoseCaptchaValidationRequested", null, C41077t.m123595o(TuplesKt.m122991a("ARKOSE_PUBLIC_KEY", String.valueOf(identityCaptchaArkoseMobileAppWidgetAction != null ? identityCaptchaArkoseMobileAppWidgetAction.getPublicKey() : null))), null, 10, null);
    }
}
