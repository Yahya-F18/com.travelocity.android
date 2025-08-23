package tw3;

import com.expedia.bookings.utils.BranchConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import sw3.AbstractC70099b;

/* compiled from: Composers.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\nJ\u000f\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\nJ\u000f\u0010\u000e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\nR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000fR\u0016\u0010\u0012\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Ltw3/m;", "Ltw3/j;", "Ltw3/q;", "writer", "Lsw3/b;", TypeaheadConstants.RESPONSE_FORMAT, "<init>", "(Ltw3/q;Lsw3/b;)V", "", "b", "()V", "q", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "p", "Lsw3/b;", "", "I", BranchConstants.BRANCH_EVENT_LEVEL, "kotlinx-serialization-json"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: tw3.m */
/* loaded from: classes11.dex */
public final class C74343m extends C74337j {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final AbstractC70099b json;

    /* renamed from: d, reason: from kotlin metadata */
    public int level;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C74343m(@NotNull InterfaceC74351q writer, @NotNull AbstractC70099b json) {
        super(writer);
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(json, "json");
        this.json = json;
    }

    @Override // tw3.C74337j
    /* renamed from: b */
    public void mo234235b() {
        m234248o(true);
        this.level++;
    }

    @Override // tw3.C74337j
    /* renamed from: c */
    public void mo234236c() {
        m234248o(false);
        m234244k("\n");
        int i14 = this.level;
        for (int i15 = 0; i15 < i14; i15++) {
            m234244k(this.json.getConfiguration().getPrettyPrintIndent());
        }
    }

    @Override // tw3.C74337j
    /* renamed from: d */
    public void mo234237d() {
        if (getWritingFirst()) {
            m234248o(false);
        } else {
            mo234236c();
        }
    }

    @Override // tw3.C74337j
    /* renamed from: p */
    public void mo234249p() {
        m234239f(' ');
    }

    @Override // tw3.C74337j
    /* renamed from: q */
    public void mo234250q() {
        this.level--;
    }
}
