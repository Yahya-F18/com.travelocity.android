package ri0;

import bf0.InterfaceC6448a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import com.google.gson.C19435m;
import ff0.EnumC27078c;
import ff0.InterfaceC27076a;
import ff0.InterfaceC27077b;
import ff0.RawBatchEvent;
import ig0.C34216d;
import ig0.InterfaceC34215c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: WebViewDataWriter.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\fH\u0017¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lri0/a;", "Lff0/a;", "Lcom/google/gson/m;", "Lig0/c;", "serializer", "Lbf0/a;", "internalLogger", "<init>", "(Lig0/c;Lbf0/a;)V", "Lff0/b;", "writer", ModuleResponse.JSON_PROPERTY_ELEMENT, "Lff0/c;", ProductTemplateFailureEventKeys.EVENT_TYPE, "", "b", "(Lff0/b;Lcom/google/gson/m;Lff0/c;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lig0/c;", "Lbf0/a;", "dd-sdk-android-webview_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: ri0.a */
/* loaded from: classes17.dex */
public final class C65473a implements InterfaceC27076a<C19435m> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC34215c<C19435m> serializer;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC6448a internalLogger;

    public C65473a(@NotNull InterfaceC34215c<C19435m> serializer, @NotNull InterfaceC6448a internalLogger) {
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        Intrinsics.checkNotNullParameter(internalLogger, "internalLogger");
        this.serializer = serializer;
        this.internalLogger = internalLogger;
    }

    @Override // ff0.InterfaceC27076a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public boolean mo64080a(@NotNull InterfaceC27077b writer, @NotNull C19435m element, @NotNull EnumC27078c eventType) {
        boolean zMo80390a;
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(element, "element");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        byte[] bArrM101937a = C34216d.m101937a(this.serializer, element, this.internalLogger);
        if (bArrM101937a == null) {
            return false;
        }
        synchronized (this) {
            zMo80390a = writer.mo80390a(new RawBatchEvent(bArrM101937a, null, 2, null), null, eventType);
        }
        return zMo80390a;
    }
}
