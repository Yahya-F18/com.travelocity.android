package com.facebook;

import android.content.Intent;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import oi3.C57552c;
import org.jetbrains.annotations.NotNull;

/* compiled from: CallbackManager.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001:\u0001\bJ)\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lcom/facebook/i;", "", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(IILandroid/content/Intent;)Z", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: com.facebook.i */
/* loaded from: classes7.dex */
public interface InterfaceC18617i {

    /* compiled from: CallbackManager.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lcom/facebook/i$a;", "", "<init>", "()V", "Lcom/facebook/i;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/facebook/i;", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: com.facebook.i$a */
    public static final class a {

        /* renamed from: a */
        @NotNull
        public static final a f60615a = new a();

        @JvmStatic
        @NotNull
        /* renamed from: a */
        public static final InterfaceC18617i m48943a() {
            return new C57552c();
        }
    }

    /* renamed from: a */
    boolean mo48942a(int requestCode, int resultCode, Intent data);
}
