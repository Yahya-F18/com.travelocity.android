package androidx.media3.common;

/* loaded from: classes.dex */
public final class VideoFrameProcessingException extends Exception {

    /* renamed from: d */
    public final long f22721d;

    public VideoFrameProcessingException(Throwable th4, long j14) {
        super(th4);
        this.f22721d = j14;
    }

    /* renamed from: a */
    public static VideoFrameProcessingException m18863a(Exception exc) {
        return m18864b(exc, -9223372036854775807L);
    }

    /* renamed from: b */
    public static VideoFrameProcessingException m18864b(Exception exc, long j14) {
        return exc instanceof VideoFrameProcessingException ? (VideoFrameProcessingException) exc : new VideoFrameProcessingException(exc, j14);
    }
}
