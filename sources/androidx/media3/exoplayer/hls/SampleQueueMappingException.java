package androidx.media3.exoplayer.hls;

import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import java.io.IOException;

/* loaded from: classes.dex */
public final class SampleQueueMappingException extends IOException {
    public SampleQueueMappingException(String str) {
        super("Unable to bind a sample queue to TrackGroup with MIME type " + str + TypeaheadConstants.DOT_VALUE);
    }
}
