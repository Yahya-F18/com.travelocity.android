package com.expedia.utils;

import android.net.Uri;
import com.google.gson.AbstractC19433k;
import com.google.gson.C19437o;
import com.google.gson.InterfaceC19431i;
import com.google.gson.InterfaceC19432j;
import com.google.gson.InterfaceC19438p;
import com.google.gson.InterfaceC19439q;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: GsonCustomSerializers.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J-\u0010\f\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\f\u0010\rJ-\u0010\u0011\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/utils/UriSerializer;", "Lcom/google/gson/j;", "Landroid/net/Uri;", "Lcom/google/gson/q;", "<init>", "()V", "Lcom/google/gson/k;", TypeaheadConstants.RESPONSE_FORMAT, "Ljava/lang/reflect/Type;", "typeOfT", "Lcom/google/gson/i;", "context", "deserialize", "(Lcom/google/gson/k;Ljava/lang/reflect/Type;Lcom/google/gson/i;)Landroid/net/Uri;", "src", "typeOfSrc", "Lcom/google/gson/p;", "serialize", "(Landroid/net/Uri;Ljava/lang/reflect/Type;Lcom/google/gson/p;)Lcom/google/gson/k;", "shopping-store_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class UriSerializer implements InterfaceC19432j<Uri>, InterfaceC19439q<Uri> {
    public static final int $stable = 0;

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.gson.InterfaceC19432j
    @NotNull
    public Uri deserialize(AbstractC19433k json, Type typeOfT, InterfaceC19431i context) {
        Uri uri = Uri.parse(String.valueOf(json != null ? json.mo53949o() : null));
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        return uri;
    }

    @Override // com.google.gson.InterfaceC19439q
    @NotNull
    public AbstractC19433k serialize(Uri src, Type typeOfSrc, InterfaceC19438p context) {
        return new C19437o(String.valueOf(src));
    }
}
