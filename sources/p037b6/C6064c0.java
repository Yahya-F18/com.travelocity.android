package p037b6;

import androidx.media3.common.Metadata;
import androidx.media3.common.util.C4197k0;
import androidx.media3.extractor.metadata.id3.CommentFrame;
import androidx.media3.extractor.metadata.id3.InternalFrame;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: GaplessInfoHolder.java */
/* renamed from: b6.c0 */
/* loaded from: classes12.dex */
public final class C6064c0 {

    /* renamed from: c */
    public static final Pattern f31734c = Pattern.compile("^ [0-9a-fA-F]{8} ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8})");

    /* renamed from: a */
    public int f31735a = -1;

    /* renamed from: b */
    public int f31736b = -1;

    /* renamed from: a */
    public boolean m26908a() {
        return (this.f31735a == -1 || this.f31736b == -1) ? false : true;
    }

    /* renamed from: b */
    public final boolean m26909b(String str) throws NumberFormatException {
        Matcher matcher = f31734c.matcher(str);
        if (!matcher.find()) {
            return false;
        }
        try {
            int i14 = Integer.parseInt((String) C4197k0.m19260i(matcher.group(1)), 16);
            int i15 = Integer.parseInt((String) C4197k0.m19260i(matcher.group(2)), 16);
            if (i14 <= 0 && i15 <= 0) {
                return false;
            }
            this.f31735a = i14;
            this.f31736b = i15;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    /* renamed from: c */
    public boolean m26910c(Metadata metadata) {
        for (int i14 = 0; i14 < metadata.m18845e(); i14++) {
            Metadata.Entry entryM18844d = metadata.m18844d(i14);
            if (entryM18844d instanceof CommentFrame) {
                CommentFrame commentFrame = (CommentFrame) entryM18844d;
                if ("iTunSMPB".equals(commentFrame.f25093f) && m26909b(commentFrame.f25094g)) {
                    return true;
                }
            } else if (entryM18844d instanceof InternalFrame) {
                InternalFrame internalFrame = (InternalFrame) entryM18844d;
                if ("com.apple.iTunes".equals(internalFrame.f25100e) && "iTunSMPB".equals(internalFrame.f25101f) && m26909b(internalFrame.f25102g)) {
                    return true;
                }
            } else {
                continue;
            }
        }
        return false;
    }
}
